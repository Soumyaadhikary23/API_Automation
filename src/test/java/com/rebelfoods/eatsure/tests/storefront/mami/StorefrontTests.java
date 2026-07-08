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
        .validateCode(testData.getExpectedStatusCode())
        .validateMessage(testData.getExpectedMessage())
        .assertAll();

        log.info("Storefront API validations completed successfully for {} platform", testData.getClientOs()); 
    }

}
