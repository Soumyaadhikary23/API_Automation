package com.rebelfoods.eatsure.tests.storefront;

import lombok.extern.slf4j.Slf4j;
import io.qameta.allure.Feature;
import io.restassured.response.Response;

import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.storefront.FreeProductsWithCategoriesAPI;
import com.rebelfoods.eatsure.asserts.storefront.VerifyFreeProductsWithCategoriesResponse;
import com.rebelfoods.eatsure.dataproviders.FreeProductsWithCategoriesDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.storefront.FreeProductsWithCategoriesTestData;

@Feature("Free Products With Categories - API tests[/v4/store/free_products_with_categories.json]")
@Slf4j
@Test(groups = {"RegressionTest", "storeFrontRegression"})
public class FreeProductsWithCategoriesTests {

    @Test(description = "Verify Free Products With Categories API returns success response with correct data across platforms", dataProvider = "mustHaveFreeProductsWithCategoriesData", dataProviderClass = FreeProductsWithCategoriesDataProvider.class, groups = {"freeProductsWithCategoriesTests"}) 

    public void testFreeProductsWithCategoriesAcrossPlatforms(FreeProductsWithCategoriesTestData testData) {
        
        Response response = FreeProductsWithCategoriesAPI.get(testData.getStoreId(), testData.getBrandId(), testData.getTotalAmount(), testData.getDeviceId(), testData.getClientOs(), testData.getAppVersion());

          VerifyFreeProductsWithCategoriesResponse.assertThat(response)
          .statusCodeIs(testData.getExpectedStatusCode())
          .responseTimeIsLessThan(5000L)
          .assertAll();

          log.info("All validations completed successfully for {} platform", testData.getClientOs()); 
    }

    @Test(description = "Verify Free Products With Categories API returns HTTP 400 error response for missing store id in api parameters", dataProvider = "missingStoreIdFreeProductsWithCategoriesData", dataProviderClass = FreeProductsWithCategoriesDataProvider.class, groups = {"freeProductsWithCategoriesTests"}) 

    public void testFreeProductsWithCategoriesWithoutStoreId(FreeProductsWithCategoriesTestData testData) {
        
        Response response = FreeProductsWithCategoriesAPI.getWithoutStoreId(testData.getBrandId(), testData.getTotalAmount(), testData.getDeviceId(), testData.getClientOs(), testData.getAppVersion());

          VerifyFreeProductsWithCategoriesResponse.assertThat(response)
          .statusCodeIs(testData.getExpectedStatusCode())
          .responseTimeIsLessThan(5000L)
          .validateStatus(testData.getExpectedStatus())
          .validateMessage(testData.getExpectedMessage())
          .validateErrorCode(testData.getExpectedErrorCode())
          .assertAll();

          log.info("Negative validation completed successfully"); 
    }

    @Test(description = "Validate Schema for Free Products With Categories API", dataProvider = "schemaValidationFreeProductsWithCategoriesData", dataProviderClass = FreeProductsWithCategoriesDataProvider.class, groups = {"freeProductsWithCategoriesTests"}) 

    public void testFreeProductsWithCategoriesSchemaValidation(FreeProductsWithCategoriesTestData testData) {
        
        Response response = FreeProductsWithCategoriesAPI.get(testData.getStoreId(), testData.getBrandId(), testData.getTotalAmount(), testData.getDeviceId(), testData.getClientOs(), testData.getAppVersion());

          VerifyFreeProductsWithCategoriesResponse.assertThat(response)
          .statusCodeIs(testData.getExpectedStatusCode())
          .responseTimeIsLessThan(5000L)
          .matchesSchema("schemas/free-products-with-categories-schema.json")
          .assertAll();

          log.info("Schema validation completed successfully"); 
    }
}
