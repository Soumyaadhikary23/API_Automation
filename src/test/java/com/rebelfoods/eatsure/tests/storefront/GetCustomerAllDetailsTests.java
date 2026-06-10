package com.rebelfoods.eatsure.tests.storefront;

import com.rebelfoods.eatsure.asserts.customer.VerifyGetCustomerAllDetails;
import com.rebelfoods.eatsure.dataproviders.GetCancellationPolicyDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.customer.GetCustomerAllDetails;
import lombok.extern.slf4j.Slf4j;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

import org.testng.annotations.Test;
import io.restassured.response.Response;

import com.rebelfoods.eatsure.api.storeFront.GetCustomerAllDetailsApi;
import com.rebelfoods.eatsure.dataproviders.GetCustomerAllDetailsDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.cart.GetCancellationPolicyTestData;

@Feature("StoreFront - Get Customer All Details - API tests[/v3/customer/get_customer_all_details.json]")
@Test(groups = {"RegressionTest", "cartRegression"})
@Severity(SeverityLevel.CRITICAL)

@Slf4j
public class GetCustomerAllDetailsTests {

    @Test(description = "Verify Get all customer details api prositive",
            dataProvider = "mustHaveGetCustomerAllDetails",
            dataProviderClass = GetCustomerAllDetails.class,
            groups = {"GetCustomerAllDetails"})

    public void testGetCustomerAllDetails(GetCustomerAllDetails testData) {

        log.info("=== Must-Have: {} ===", testData.getTestName());

        Response response = GetCustomerAllDetailsApi.getCustomerAllDetails(
                testData.getAppVersion(),
                testData.getDeviceId(),
                testData.getClientOs());

        VerifyGetCustomerAllDetails.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode2())
                .responseTimeIsLessThan(500)
                .validateSchema()
                .validateCustomerId()
                .validatePhoneNumber()
                .validateCustomerName()
                .validateStatus()
                .validateLocation()
                .validateWalletBalance()
                .validateAccessToken();

        log.info("GetCustomerAllDetails status code: {}", response.getStatusCode());
    }
    @Test(groups = {"Negative"})
    public void verifyGetCustomerDetailsWithInvalidToken() {

        Response response =
                GetCustomerAllDetailsApi.getCustomerAllDetailsWithCustomToken(
                        "12.0.0",
                        "f2857420-63ec-11f1-9185-b7696b17a0e0",
                        "eatsure_android",
                        "invalid_token_123");

        VerifyGetCustomerAllDetails.assertThat(response)
                .statusCodeIs(401);

        log.info("Response : {}", response.asPrettyString());
    }

    @Test(groups = {"Negative"})
    public void verifyGetCustomerDetailsWithBlankToken() {

        Response response =
                GetCustomerAllDetailsApi.getCustomerAllDetailsWithCustomToken(
                        "12.0.0",
                        "f2857420-63ec-11f1-9185-b7696b17a0e0",
                        "eatsure_android",
                        "");

        VerifyGetCustomerAllDetails.assertThat(response)
                .statusCodeIs(401);
    }

    @Test(groups = {"Negative"})
    public void verifyGetCustomerDetailsWithNullToken() {

        Response response =
                GetCustomerAllDetailsApi.getCustomerAllDetailsWithCustomToken(
                        "12.0.0",
                        "f2857420-63ec-11f1-9185-b7696b17a0e0",
                        "eatsure_android",
                        null);

        VerifyGetCustomerAllDetails.assertThat(response)
                .statusCodeIs(401);
    }

    @Test(groups = {"Negative"})
    public void verifyGetCustomerDetailsWithInvalidClientOs() {

        Response response =
                GetCustomerAllDetailsApi.getCustomerAllDetails(
                        "12.0.0",
                        "f2857420-63ec-11f1-9185-b7696b17a0e0",
                        "windows");

        VerifyGetCustomerAllDetails.assertThat(response)
                .statusCodeIs(400);

        log.info(response.asPrettyString());
    }

    @Test(groups = {"Negative"})
    public void verifyGetCustomerDetailsWithBlankClientOs() {

        Response response =
                GetCustomerAllDetailsApi.getCustomerAllDetails(
                        "12.0.0",
                        "f2857420-63ec-11f1-9185-b7696b17a0e0",
                        "");

        VerifyGetCustomerAllDetails.assertThat(response)
                .statusCodeIs(400);
    }

    @Test(groups = {"Negative"})
    public void verifyGetCustomerDetailsWithInvalidDeviceId() {

        Response response =
                GetCustomerAllDetailsApi.getCustomerAllDetails(
                        "12.0.0",
                        "INVALID_DEVICE_ID",
                        "eatsure_android");

        VerifyGetCustomerAllDetails.assertThat(response)
                .statusCodeIs(400);
    }

}


