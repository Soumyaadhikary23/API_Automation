package com.rebelfoods.eatsure.stepDefinition;

import com.rebelfoods.eatsure.utils.TestDataBuild;
import com.rebelfoods.eatsure.utils.TokenManager;
import com.rebelfoods.eatsure.utils.Utils;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static org.testng.Assert.*;


@Test
public class SurePointBreakup_StepDefination extends Utils {
    public static RequestSpecification request;
    public static Response response;

    TestDataBuild data=new TestDataBuild();
    public void surePointBreakup() throws Exception {
        RequestSpecification spec = requestSpecification();
        String token = TokenManager.getToken();

        response =
                given()
                        .log().all()
                        .spec(spec)
                        .header("darthvader", token)
                        .header("device_id", getGlobalValue("deviceid"))
                        .header("App-Version", getGlobalValue("appversion"))
                        // Hard-coded lat/long to mirror the working curl
                        .header("latitude", "19.01352")
                        .header("longitude", "73.03026")
                        .body(data.surepointBreakup())
                .when()
                        .post("v4/sure_points_breakup.json");

        validateCouponInfo(response);


    }



    @SuppressWarnings("unchecked")
    private void validateCouponInfo(Response response) {
        JsonPath js = response.jsonPath();
        System.out.println("Response status: " + response.getStatusCode());
System.out.println("Response body: " + response.getBody().asString());

        // coupon_info array must exist and size <= 3
        java.util.List<java.util.Map<String, Object>> couponInfo = js.getList("coupon_info");
        assertNotNull(couponInfo, "coupon_info should not be null");
        assertTrue(couponInfo.size() <= 3, "coupon_info size should be <= 3");

        int falseInclusiveCount = 0;

        for (java.util.Map<String, Object> coupon : couponInfo) {
            String title = (String) coupon.get("title");
            String type  = (String) coupon.get("type");
            Object dataObj = coupon.get("data"); // may be null

            // Title: not null
            assertNotNull(title, "title should not be null");

            // Type: allowed values
            assertTrue(
                    "unavailable".equals(type) ||
                            "available".equals(type) ||
                            "best_coupon".equals(type),
                    "type should be one of [unavailable, available, best_coupon]"
            );

            // data key must exist (null allowed)
            assertTrue(coupon.containsKey("data"), "data key must exist");

            if (dataObj == null) {
                continue;
            }

            java.util.List<java.util.Map<String, Object>> dataList =
                    (java.util.List<java.util.Map<String, Object>>) dataObj;

            boolean checkInnerRules = "best_coupon".equals(type) || "available".equals(type);

            for (java.util.Map<String, Object> d : dataList) {
                if (checkInnerRules) {
                    Number totalDisc = (Number) d.get("total_coupon_discount_in_currency");
                    assertNotNull(totalDisc, "total_coupon_discount_in_currency should exist");
                    assertTrue(totalDisc.doubleValue() >= 0,
                            "total_coupon_discount_in_currency should not be negative");

                    Number discountElig = (Number) d.get("discount_eligiblity");
                    assertNotNull(discountElig, "discount_eligiblity should exist");
                    assertEquals(discountElig.intValue(), 1,
                            "discount_eligiblity should be 1 when type is best_coupon/available");

                    Number deficit = (Number) d.get("deficit_amount");
                    assertNotNull(deficit, "deficit_amount should exist");
                    assertTrue(deficit.doubleValue() >= 0,
                            "deficit_amount should not be negative");
                }

                Boolean isInclusive =
                        (Boolean) d.get("is_inclusive_of_auto_applied_coupons");
                Number totalWithAuto =
                        (Number) d.get("total_coupon_discount_for_cart_with_auto_applied_coupons");

                if (Boolean.FALSE.equals(isInclusive)) {
                    falseInclusiveCount++;
                    assertNotNull(totalWithAuto,
                            "total_coupon_discount_for_cart_with_auto_applied_coupons should exist");
                    assertEquals(totalWithAuto.intValue(), 0,
                            "When is_inclusive_of_auto_applied_coupons is false, "
                                    + "total_coupon_discount_for_cart_with_auto_applied_coupons must be 0");
                }
            }
        }

        // exactly one object with is_inclusive_of_auto_applied_coupons = false
        assertEquals(falseInclusiveCount, 1,
                "Exactly one data object should have is_inclusive_of_auto_applied_coupons = false");
    }




}

