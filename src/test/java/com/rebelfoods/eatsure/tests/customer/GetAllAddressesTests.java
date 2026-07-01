package com.rebelfoods.eatsure.tests.customer;

import com.rebelfoods.eatsure.api.customer.GetAllAddressesAPI;
import com.rebelfoods.eatsure.asserts.customer.VerifyGetAllAddressesResponse;
import com.rebelfoods.eatsure.dataproviders.GetAllAddressesDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.customer.GetAllAddressesTestData;
import com.rebelfoods.eatsure.tests.BaseTest;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

import org.testng.annotations.Test;
@Feature("Get All Addresses - API tests[/v1/store/get_all_addresses.json]")
@Slf4j
@Test(groups = {"RegressionTest", "customerRegression"})
public class GetAllAddressesTests extends BaseTest {

     @Test(description = "Verify Get All Addresses API returns success response with correct data across platforms", dataProvider = "mustHaveGetAllAddressesData", dataProviderClass = GetAllAddressesDataProvider.class, groups = {"getAllAddressesTests"})  

    @Severity(SeverityLevel.CRITICAL)
     public void testGetAllAddressesWithCompleteValidationsAcrossPlatforms(GetAllAddressesTestData testData) {

          Response response = GetAllAddressesAPI.get(testData.getBrandId(), testData.getClientOs(), testData.getAppVersion());

          VerifyGetAllAddressesResponse.assertThat(response)
          .statusCodeIs(testData.getExpectedStatusCode())
          .responseTimeIsLessThan(5000L)
          .matchesSchema("schemas/get-all-addresses-schema.json")
          .assertAll();

          log.info("All validations completed successfully for {} platform", testData.getClientOs());  
     }   
     
      @Test(description = "Verify Get All Addresses API returns correct error response for missing client os in api params", dataProvider = "missingClientOsGetAllAddressesData", dataProviderClass = GetAllAddressesDataProvider.class, groups = {"getAllAddressesTests"})  

    @Severity(SeverityLevel.CRITICAL)
     public void testGetAllAddressesWithoutClientOs(GetAllAddressesTestData testData) {

          Response response = GetAllAddressesAPI.getWithoutClientOs(testData.getBrandId(), testData.getClientOs(), testData.getAppVersion());

          VerifyGetAllAddressesResponse.assertThat(response)
          .statusCodeIs(testData.getExpectedStatusCode())
          .responseTimeIsLessThan(5000L)
          .validateMessage(testData.getExpectedMessage())
          .validateErrorCode(testData.getExpectedErrorCode())
          .assertAll();

          log.info("Negative validation completed successfully");  
     } 
}
