package com.rebelfoods.eatsure.tests.cart;

import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.cart.GetCancellationPolicyAPI;
import com.rebelfoods.eatsure.asserts.cart.VerifyCancellationPolicyResponse;
import com.rebelfoods.eatsure.dataproviders.GetCancellationPolicyDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.cart.GetCancellationPolicyTestData;
import com.rebelfoods.eatsure.tests.BaseTest;

import lombok.extern.slf4j.Slf4j;
import io.qameta.allure.Feature;
import io.restassured.response.Response;

@Feature("Get Cancellation Policy - API tests[/v1/cart/get_cancellation_policy.json]")
@Slf4j
@Test(groups = {"RegressionTest", "cartRegression"})
public class GetCancellationPolicyTests extends BaseTest {

     @Test(description = "Verify Get Cancellation Policy API returns success response with correct data across platforms", dataProvider = "mustHaveCancellationPolicyData", dataProviderClass = GetCancellationPolicyDataProvider.class, groups = {"cancellationPolicyTests"})  

     public void testCancellationPolicyWithCompleteValidationsAcrossPlatforms(GetCancellationPolicyTestData testData) {

          Response response = GetCancellationPolicyAPI.get(testData.getStoreId(), testData.getStoreCode(), testData.getCountryCode(), testData.getDeviceId(), testData.getClientOs());

          VerifyCancellationPolicyResponse.assertThat(response)
          .statusCodeIs(200)
          .responseTimeIsLessThan(5000L)
          .matchesSchema("schemas/get-cancellation-policy-schema.json")
          .validateCode(testData.getExpectedCode())
          .validateMessage(testData.getExpectedMessage())
          .validateIsActive(testData.getExpectedIsActive())
          .validateHeading(testData.getExpectedHeading())
          .validateSubHeading(testData.getExpectedSubHeading())
          .validateFooterText(testData.getExpectedFooterText())
          .validateLinkUrl(testData.getExpectedLinkUrl())
          .assertAll();

          log.info("All validations completed successfully for {} platform", testData.getClientOs());  
     }       

      @Test(description = "Verify Get Cancellation Policy API returns proper error response for incorrect/missing parameters", dataProvider = "negativeCancellationPolicyData", dataProviderClass = GetCancellationPolicyDataProvider.class, groups = {"cancellationPolicyTests"})  

     public void testCancellationPolicyWithNegativeData(GetCancellationPolicyTestData testData) {

          Response response = GetCancellationPolicyAPI.get(testData.getStoreId(), testData.getStoreCode(), testData.getCountryCode(), testData.getDeviceId(), testData.getClientOs());

          VerifyCancellationPolicyResponse assertThat = VerifyCancellationPolicyResponse.assertThat(response)
          .statusCodeIs(400)
          .containsValue(testData.getExpectedMessage());

          //Validate status field if present in response
          if(response.jsonPath().get("status") != null) {
            assertThat.validateStatus(testData.getExpectedStatus());
          }

          //Validate error_code field if present in response
          if(response.jsonPath().get("error_code") != null) {
            assertThat.validateErrorCode(testData.getExpectedErrorCode());
          }

          assertThat.assertAll();
     }    

      @Test(description = "Verify Get Cancellation Policy API returns proper error response if auth token is not provided", dataProvider = "authTokenCancellationPolicyData", dataProviderClass = GetCancellationPolicyDataProvider.class, groups = {"cancellationPolicyTests"})  

     public void testCancellationPolicyWithoutAuthToken(GetCancellationPolicyTestData testData) {

          Response response = GetCancellationPolicyAPI.getWithoutAuthToken(testData.getStoreId(), testData.getStoreCode(), testData.getCountryCode(), testData.getDeviceId(), testData.getClientOs());

           VerifyCancellationPolicyResponse.assertThat(response)
          .statusCodeIs(401)
          .validateMessage(testData.getExpectedMessage())
          .validateErrorCode(testData.getExpectedErrorCode())
          .assertAll();
     } 

}
