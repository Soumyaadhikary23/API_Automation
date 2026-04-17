package com.rebelfoods.eatsure.tests.ordering;

import com.rebelfoods.eatsure.api.ordering.ClearCartAPI;
import com.rebelfoods.eatsure.asserts.ordering.VerifyClearCartResponse;
import com.rebelfoods.eatsure.dataproviders.ClearCartDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.ordering.ClearCartTestData;

import io.qameta.allure.Feature;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;

@Feature("Clear Cart - API tests[/v1/order/clear_cart.json]")
@Slf4j
@Test(groups = {"RegressionTest", "orderingRegression"})
public class ClearCartTests {

    @Test(description = "Verify Clear Cart API returns success response with correct data across platforms", dataProvider = "mustHaveClearCartData", dataProviderClass = ClearCartDataProvider.class, groups = {"clearCartTests"}) 

     public void testClearCartWithCompleteValidationsAcrossPlatforms(ClearCartTestData testData) {

        Response response = ClearCartAPI.get(testData.getCustomerId(), testData.getAppVersion(), testData.getDeviceId(), testData.getClientOs());

        VerifyClearCartResponse.assertThat(response)
        .statusCodeIs(200)
        .responseTimeIsLessThan(5000L)
        .matchesSchema("schemas/clear-cart-schema.json")
        .validateCustomerId(testData.getExpectedCustomerId())
        .validateAuthenticatedCustomerId(testData.getExpectedAuthenticatedCustomerId())
        .assertAll();

        log.info("All validations completed successfully for {} platform", testData.getClientOs()); 
    }

     @Test(description = "Verify Clear Cart API returns correct error response if client os is not provided", dataProvider = "negativeClearCartData", dataProviderClass = ClearCartDataProvider.class, groups = {"clearCartTests"}) 
     
     public void testClearCartWithoutClientOs(ClearCartTestData testData) {
         
         Response response = ClearCartAPI.getWithoutClientOs(testData.getCustomerId(), testData.getAppVersion(), testData.getDeviceId(), testData.getClientOs());

         VerifyClearCartResponse.assertThat(response)
         .statusCodeIs(401)
         .validateMessage(testData.getExpectedMessage())             
         .validateErrorCode(testData.getExpectedErrorCode())
         .assertAll();
     }

      @Test(description = "Verify Clear Cart API returns correct error response if auth token is not provided", dataProvider = "authTokenClearCartData", dataProviderClass = ClearCartDataProvider.class, groups = {"clearCartTests"}) 
     
     public void testClearCartWithoutAuthToken(ClearCartTestData testData) {
         
         Response response = ClearCartAPI.getWithoutAuthToken(testData.getCustomerId(), testData.getAppVersion(), testData.getDeviceId(), testData.getClientOs());

         VerifyClearCartResponse.assertThat(response)
         .statusCodeIs(401)
         .validateMessage(testData.getExpectedMessage())             
         .validateErrorCode(testData.getExpectedErrorCode())
         .assertAll();
     }
}
