package com.rebelfoods.eatsure.tests.d2c;

import com.rebelfoods.eatsure.api.d2c.GetD2CBrandConfigAPI;
import com.rebelfoods.eatsure.asserts.d2c.VerifyGetD2CBrandConfigResponse;
import com.rebelfoods.eatsure.dataproviders.GetD2CBrandConfigDataProvider;
import com.rebelfoods.eatsure.tests.BaseTest;
import com.rebelfoods.eatsure.pojo.testdata.d2c.GetD2CBrandConfigTestData;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

import org.testng.annotations.Test;

@Feature("Get D2C Brand Config - API tests[/v3/get_d2c_brand_config.json]")
@Slf4j
@Test(groups = {"RegressionTest", "d2cRegression"})
public class GetD2CBrandConfigTests extends BaseTest {

    @Test(description = "Verify Get D2C Brand Config API returns success response with correct data", dataProvider = "mustHaveGetD2CBrandConfigData", dataProviderClass = GetD2CBrandConfigDataProvider.class, groups = {"d2cRegression"})  
    @Severity(SeverityLevel.CRITICAL)
    public void testGetD2CBrandConfigWithValidData(GetD2CBrandConfigTestData testData) {
        
        Response response = GetD2CBrandConfigAPI.get(testData.getName(), testData.getClientOs(), testData.getAppVersion(), testData.getDeviceId());

          VerifyGetD2CBrandConfigResponse.assertThat(response)
          .statusCodeIs(testData.getExpectedStatusCode())
          .responseTimeIsLessThan(5000L)
          .assertAll();

          log.info("All validations completed successfully for {} platform", testData.getClientOs());  
    }

    @Test(description = "Verify Get D2C Brand Config API returns error response when name header is missing", dataProvider = "missingNameGetD2CBrandConfigData", dataProviderClass = GetD2CBrandConfigDataProvider.class, groups = {"d2cRegression"})  
    @Severity(SeverityLevel.CRITICAL)
    public void testGetD2CBrandConfigWithMissingName(GetD2CBrandConfigTestData testData) {
        
        Response response = GetD2CBrandConfigAPI.getWithoutName(testData.getClientOs(), testData.getAppVersion(), testData.getDeviceId());

          VerifyGetD2CBrandConfigResponse.assertThat(response)
          .statusCodeIs(testData.getExpectedStatusCode())
          .responseTimeIsLessThan(5000L)
          .validateMessage(testData.getExpectedMessage())
          .assertAll();

          log.info("All validations completed successfully for {} platform", testData.getClientOs());  
    }
    
    @Test(description = "Verify Get D2C Brand Config API returns error response when client_os header is missing", dataProvider = "missingClientOsGetD2CBrandConfigData", dataProviderClass = GetD2CBrandConfigDataProvider.class, groups = {"d2cRegression"})  
    @Severity(SeverityLevel.CRITICAL)
    public void testGetD2CBrandConfigWithMissingClientOs(GetD2CBrandConfigTestData testData) {
        
        Response response = GetD2CBrandConfigAPI.getWithoutClientOs(testData.getName(), testData.getAppVersion(), testData.getDeviceId());

          VerifyGetD2CBrandConfigResponse.assertThat(response)
          .statusCodeIs(testData.getExpectedStatusCode())
          .responseTimeIsLessThan(5000L)
          .validateMessage(testData.getExpectedMessage())
          .assertAll();

          log.info("All validations completed successfully for {} platform", testData.getClientOs());  
    }

    @Test(description = "Verify response schema for Get D2C Brand Config API", dataProvider = "schemaValidationGetD2CBrandConfigData", dataProviderClass = GetD2CBrandConfigDataProvider.class, groups = {"d2cRegression"})  
    @Severity(SeverityLevel.CRITICAL)
    public void testGetD2CBrandConfigWithSchemaValidation(GetD2CBrandConfigTestData testData) {
        
        Response response = GetD2CBrandConfigAPI.get(testData.getName(), testData.getClientOs(), testData.getAppVersion(), testData.getDeviceId());

          VerifyGetD2CBrandConfigResponse.assertThat(response)
          .statusCodeIs(testData.getExpectedStatusCode())
          .matchesSchema("schemas/get-d2c-brand-config-schema.json")
          .assertAll();

          log.info("All validations completed successfully for {} platform", testData.getClientOs());  
    }
}
