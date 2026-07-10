package com.rebelfoods.eatsure.tests.storefront;

import com.rebelfoods.eatsure.api.storefront.GetV3LoyaltyAPI;
import com.rebelfoods.eatsure.asserts.storefront.VerifyV3loyaltyDataResponse;
import com.rebelfoods.eatsure.dataproviders.v3loyaltyDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.storefront.GetV3loyaltyTestData;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;

@Feature("StoreFront - Get V3 loaylty api - API tests[v3/loyalty.json]")
    @Severity(SeverityLevel.CRITICAL)
    @Slf4j
    public class GetV3LoyaltyTests {

        @Test(groups = {"RegressionTest", "storefrontRegression", "V3loyaltyRegression"},
                dataProvider = "mustHaveV3loyaltyData",
                dataProviderClass = v3loyaltyDataProvider.class)
        public void positiveV3loyaltyTests(GetV3loyaltyTestData testData) throws Exception {
            log.info("=== Must-Have: {} ===", testData.getTestName());
            Response response= GetV3LoyaltyAPI.get(
                    testData.getStoreId(),
                    testData.getClientOs());
            VerifyV3loyaltyDataResponse.assertThat(response)
                    .statusCodeIs(testData.getExpectedStatusCode())
                    .validateSchema()
                    .validateErrorCode()
                    .validateLoyaltyCardDataExists()
                    .validateCardType("new_customer")
                    .validateBenefitsExist()
                    .validateLoyaltyPlanId(4)
                    .validateLoyaltyPlanName("elite")
                    .validateLoyaltySavingsCopiesExist()
                    .validateCustomerMigrationDataExists()
                    .assertAll();
        }
        @Test(groups = {"Negative"})
        public void blankLoyaltyCradDataTests() {
            Response response = GetV3LoyaltyAPI.withoutLoyaltyCardDataParam(
                    "online",
                    "10629",
                    1,
                    "eatsure_android");
            VerifyV3loyaltyDataResponse.assertThat(response)
                    .statusCodeIs(400)
                    .validateMissingLoyaltyParamsError()
                    .assertAll();

        }

        @Test(groups = {"Negative"})
        public void withoutModeParamTest() {
            Response response = GetV3LoyaltyAPI.withoutModeParam(
                    true,
                    "10629",
                    1,
                    "eatsure_android");
            VerifyV3loyaltyDataResponse.assertThat(response)
                    .statusCodeIs(400)
                    .validateMissingModeParamError()
                    .assertAll();
        }

        @Test(groups = {"Negative"})
        public void withoutStoreIdParamTest() {
            Response response = GetV3LoyaltyAPI.withoutStoreIdParam(
                    true,
                    "online",
                    1,
                    "eatsure_android");
            VerifyV3loyaltyDataResponse.assertThat(response)
                    .statusCodeIs(200)
                    .assertAll();
        }

        @Test(groups = {"Negative"})
        public void withoutLoyaltyPhaseFourParamTest() {
            Response response = GetV3LoyaltyAPI.withoutLoyaltyPhaseFourParam(
                    true,
                    "online",
                    "10629",
                    "eatsure_android");
            VerifyV3loyaltyDataResponse.assertThat(response)
                    .statusCodeIs(200)
                    .assertAll();
        }

        @Test(groups = {"Negative"})
        public void withoutClientOsParamTest() {
            Response response = GetV3LoyaltyAPI.withoutClientOsParam(
                    true,
                    "online",
                    "10629",
                    1);
            VerifyV3loyaltyDataResponse.assertThat(response)
                    .statusCodeIs(400)
                    .containsValue("platform_name is required!")
                    .assertAll();
        }




    }


