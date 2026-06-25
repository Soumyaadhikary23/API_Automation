package com.rebelfoods.eatsure.tests.storefront;

import lombok.extern.slf4j.Slf4j;
import io.qameta.allure.Feature;
import io.restassured.response.Response;

import com.rebelfoods.eatsure.tests.BaseTest;
import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.storefront.GetEatsureBrandsWithInfoAPI;
import com.rebelfoods.eatsure.asserts.storefront.VerifyGetEatsureBrandsWithInfoResponse;
import com.rebelfoods.eatsure.dataproviders.GetEatsureBrandsWithInfoDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.storefront.GetEatsureBrandsWithInfoTestData;

@Feature("Get Eatsure Brands With Info - API tests[/v3/store/get_eatsure_brands_with_info.json]")
@Slf4j
@Test(groups = {"RegressionTest", "storeFrontRegression"})
public class GetEatsureBrandsWithInfoTests extends BaseTest {

     @Test(description = "Verify Get Eatsure Brands With Info API returns success response with correct data across platforms", dataProvider = "mustHaveGetEatsureBrandsWithInfoData", dataProviderClass = GetEatsureBrandsWithInfoDataProvider.class, groups = {"getEatsureBrandsWithInfoTests"})  

     public void testGetEatsureBrandsWithInfoAcrossPlatforms(GetEatsureBrandsWithInfoTestData testData) {

          Response response = GetEatsureBrandsWithInfoAPI.get(testData.getStoreId(), testData.getDeviceId(), testData.getClientOs());

          VerifyGetEatsureBrandsWithInfoResponse.assertThat(response)
          .statusCodeIs(200)
          .responseTimeIsLessThan(5000L)
          .validateCode(testData.getExpectedCode())
          .validateMessage(testData.getExpectedMessage())
          .assertAll();

          log.info("All validations completed successfully for {} platform", testData.getClientOs());  
     }       

     @Test(description = "Schema validation for Get Eatsure Brands With Info API", dataProvider = "schemaGetEatsureBrandsWithInfoData", dataProviderClass = GetEatsureBrandsWithInfoDataProvider.class, groups = {"getEatsureBrandsWithInfoTests"})  

     public void testGetEatsureBrandsWithInfoResponseSchema(GetEatsureBrandsWithInfoTestData testData) {

          Response response = GetEatsureBrandsWithInfoAPI.get(testData.getStoreId(), testData.getDeviceId(), testData.getClientOs());

          VerifyGetEatsureBrandsWithInfoResponse.assertThat(response)
          .statusCodeIs(200)
          .responseTimeIsLessThan(5000L)
          .matchesSchema("schemas/get-eatsure-brands-with-info-schema.json")
          .assertAll();

          log.info("Schema validation completed successfully for {} platform", testData.getClientOs());  
     } 
     
     @Test(description = "Verify authentication error for Get Eatsure Brands With Info API", dataProvider = "schemaGetEatsureBrandsWithInfoData", dataProviderClass = GetEatsureBrandsWithInfoDataProvider.class, groups = {"getEatsureBrandsWithInfoTests"})  

     public void testGetEatsureBrandsWithInfoAuthTokenError(GetEatsureBrandsWithInfoTestData testData) {

          Response response = GetEatsureBrandsWithInfoAPI.getWithoutAutoToken(testData.getStoreId(), testData.getDeviceId(), testData.getClientOs());

          VerifyGetEatsureBrandsWithInfoResponse.assertThat(response)
          .statusCodeIs(401)
          .responseTimeIsLessThan(5000L)
          .validateMessage("Invalid/Missing token")
          .validateErrorCode("401")
          .assertAll();

          log.info("Authentication error validation completed successfully for {} platform", testData.getClientOs());  
     } 
}
