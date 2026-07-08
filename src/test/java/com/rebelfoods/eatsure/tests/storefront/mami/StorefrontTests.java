package com.rebelfoods.eatsure.tests.storefront.mami;

import io.qameta.allure.Feature;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.mami.StorefrontAPI;
import com.rebelfoods.eatsure.asserts.mami.VerifyStorefrontResponse;
import com.rebelfoods.eatsure.dataproviders.StorefrontDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.mami.StorefrontTestData;

@Feature("Storefront - API tests[/v4/mami/storefront.json]")
@Slf4j
@Test(groups = {"RegressionTest", "storeFrontRegression", "mamiRegression"})
public class StorefrontTests {

    @Test(description = "Verify Storefront API returns success response across all platforms", groups = {"storefrontTests", "mamiRegression"}, dataProvider = "mustHaveStorefrontData", dataProviderClass = StorefrontDataProvider.class) 
    public void testStorefrontWithCompleteValidationsAcrossPlatforms(StorefrontTestData testData) {
       
         Response response = StorefrontAPI.get(testData.getStoreId(), testData.getBrandId(), testData.getDeviceId(), testData.getClientOs());

        VerifyStorefrontResponse.assertThat(response)
        .statusCodeIs(testData.getExpectedStatusCode())
        .responseTimeIsLessThan(5000L)
        .matchesSchema("schemas/storefront-schema.json")
        .validateCode(testData.getExpectedCode())
        .validateMessage(testData.getExpectedMessage())
        .assertAll();

        log.info("Storefront API validations completed successfully for {} platform", testData.getClientOs()); 
    }

    @Test(description = "Verify Storefront API returns error response when store id is missing in API params", groups = {"storefrontTests", "mamiRegression"}, dataProvider = "missingStoreIdStorefrontData", dataProviderClass = StorefrontDataProvider.class) 
    public void testStorefrontWithMissingStoreId(StorefrontTestData testData) {
       
         Response response = StorefrontAPI.getWithoutStoreId(testData.getBrandId(), testData.getDeviceId(), testData.getClientOs());

        VerifyStorefrontResponse.assertThat(response)
        .statusCodeIs(testData.getExpectedStatusCode())
        .responseTimeIsLessThan(5000L)
        .validateCode(testData.getExpectedCode())
        .validateMessage(testData.getExpectedMessage())
        .assertAll();

        log.info("Storefront API negative validation completed successfully"); 
    }

    @Test(description = "Verify Storefront API returns error response when brand id is missing in API params", groups = {"storefrontTests", "mamiRegression"}, dataProvider = "missingBrandIdStorefrontData", dataProviderClass = StorefrontDataProvider.class) 
    public void testStorefrontWithMissingBrandId(StorefrontTestData testData) {
       
         Response response = StorefrontAPI.getWithoutBrandId(testData.getStoreId(), testData.getDeviceId(), testData.getClientOs());

        VerifyStorefrontResponse.assertThat(response)
        .statusCodeIs(testData.getExpectedStatusCode())
        .responseTimeIsLessThan(5000L)
        .validateCode(testData.getExpectedCode())
        .validateMessage(testData.getExpectedMessage())
        .assertAll();

        log.info("Storefront API negative validation completed successfully"); 
    }

    @Test(description = "Verify Storefront API returns error response when client os is missing in API params", groups = {"storefrontTests", "mamiRegression"}, dataProvider = "missingClientOsStorefrontData", dataProviderClass = StorefrontDataProvider.class) 
    public void testStorefrontWithMissingClientOs(StorefrontTestData testData) {
       
         Response response = StorefrontAPI.getWithoutClientOs(testData.getBrandId(), testData.getStoreId(), testData.getDeviceId());

        VerifyStorefrontResponse.assertThat(response)
        .statusCodeIs(testData.getExpectedStatusCode())
        .responseTimeIsLessThan(5000L)
        .validateCode(testData.getExpectedCode())
        .validateMessage(testData.getExpectedMessage())
        .assertAll();

        log.info("Storefront API negative validation completed successfully"); 
    }
    
    @Test(description = "Verify Storefront API returns correct response with empty data when store id is invalid", groups = {"storefrontTests", "mamiRegression"}, dataProvider = "invalidStoreIdStorefrontData", dataProviderClass = StorefrontDataProvider.class) 
    public void testStorefrontWithInvalidStoreId(StorefrontTestData testData) {
       
         Response response = StorefrontAPI.get(testData.getBrandId(), testData.getStoreId(), testData.getDeviceId(), testData.getClientOs());

        VerifyStorefrontResponse.assertThat(response)
        .statusCodeIs(testData.getExpectedStatusCode())
        .responseTimeIsLessThan(5000L)
        .validateCode(testData.getExpectedCode())
        .validateMessage(testData.getExpectedMessage())
        .validatePageSections(testData.getExpectedPageSections())
        .assertAll();

        log.info("Storefront API negative validation completed successfully"); 
    }

}
