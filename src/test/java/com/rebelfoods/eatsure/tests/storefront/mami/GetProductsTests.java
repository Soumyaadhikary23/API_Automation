package com.rebelfoods.eatsure.tests.storefront.mami;

import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.mami.GetProductsAPI;
import com.rebelfoods.eatsure.asserts.mami.VerifyGetProductsResponse;
import com.rebelfoods.eatsure.dataproviders.MamiDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.mami.GetProductsTestData;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Feature("Mami - Get Products - API tests[/v3/mami/get_products.json]")
@Slf4j
@Test(groups = {"RegressionTest", "storeFrontRegression", "mamiRegression"})
public class GetProductsTests {

    @Test(description = "Verify get products returns collections, products with correct store/brand across platforms",
            dataProvider = "mustHaveGetProductsData", dataProviderClass = MamiDataProvider.class,
            groups = {"mamiRegression", "Smoke", "getProductsTests"})
    @Severity(SeverityLevel.CRITICAL)
    public void testGetProductsWithValidData(GetProductsTestData testData) {
        log.info("=== Must-Have: {} ===", testData.getTestName());

        Response response = GetProductsAPI.get(testData.getStoreId(), testData.getBrandId(),
                testData.getClientOs(), testData.getDeviceId(), testData.getSubCategories());

        VerifyGetProductsResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode())
                .responseTimeIsLessThan(5000L)
                .collectionsArrayIsNotEmpty()
                .collectionsHaveRequiredFields()
                .firstCollectionHasProducts()
                .firstCollectionNameIs(testData.getExpectedCollectionName())
                .productsHaveRequiredFields()
                .allProductsHaveStoreId(testData.getExpectedStoreId())
                .allProductsHaveBrandId(testData.getExpectedBrandId())
                .allProductsHaveBrandName(testData.getExpectedBrandName())
                .productsHaveValidPrices()
                .productsHaveValidVegFlag()
                .productsHaveValidAvailabilityFlag()
                .productsHaveValidActiveFlag()
                .verifySubCategories(testData.getExpectedSubCategories())
                .assertAll();

        log.info("Must-Have test '{}' completed successfully", testData.getTestName());

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Test(description = "Verify product details, share, safety section, promo/offer tags across platforms",
            dataProvider = "goodToHaveGetProductsData", dataProviderClass = MamiDataProvider.class,
            groups = {"mamiRegression", "getProductsTests"})
    @Severity(SeverityLevel.NORMAL)
    public void testGetProductsGoodToHaveValidations(GetProductsTestData testData) {
        log.info("=== Good-to-Have: {} ===", testData.getTestName());

        Response response = GetProductsAPI.get(testData.getStoreId(), testData.getBrandId(),
                testData.getClientOs(), testData.getDeviceId(), testData.getSubCategories());

        VerifyGetProductsResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode())
                .firstCollectionHasProducts()
                .productsHaveDetailsObject()
                .productsDisplayPriceMatchesPrice()
                .productsHaveProductCode()
                .productsHavePromoTagsArray()
                .productsHaveOfferTagsArray()
                .collectionsHaveCombosArray()
                .hasShareObject()
                .hasShowBannerImage()
                .hasSafetySection()
                .assertAll();

        log.info("Good-to-Have test '{}' completed successfully", testData.getTestName());

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Test(description = "Verify get products with invalid/edge-case parameters",
            dataProvider = "negativeGetProductsData", dataProviderClass = MamiDataProvider.class,
            groups = {"mamiRegression", "getProductsTests", "NegativeTests"})
    @Severity(SeverityLevel.NORMAL)
    public void testGetProductsNegativeScenarios(GetProductsTestData testData) {
        log.info("=== Negative: {} ===", testData.getTestName());

        Response response = GetProductsAPI.get(testData.getStoreId(), testData.getBrandId(),
                testData.getClientOs(), testData.getDeviceId(), testData.getSubCategories());

        VerifyGetProductsResponse verifyResponse = VerifyGetProductsResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode());

        if (Boolean.TRUE.equals(testData.getValidateResponseBody())) {
            if (testData.getExpectedStatusCode() == 400) {
                verifyResponse
                        .hasBusinessErrorCode(testData.getExpectedErrorCode())
                        .hasBusinessErrorMessage(testData.getExpectedErrorMessage());
            } else if (testData.getExpectedStatusCode() == 200) {
                verifyResponse.collectionsArrayIsNotEmpty();
            }
        }

        verifyResponse.assertAll();

        log.info("Negative test '{}' completed successfully", testData.getTestName());

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Test(description = "Verify get products response matches JSON schema across platforms",
            dataProvider = "schemaGetProductsData", dataProviderClass = MamiDataProvider.class,
            groups = {"mamiRegression", "getProductsTests", "schemaValidation"})
    @Severity(SeverityLevel.CRITICAL)
    public void testGetProductsSchemaValidation(GetProductsTestData testData) {
        log.info("=== Schema: {} ===", testData.getTestName());

        Response response = GetProductsAPI.get(testData.getStoreId(), testData.getBrandId(),
                testData.getClientOs(), testData.getDeviceId(), testData.getSubCategories());

        VerifyGetProductsResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode())
                .matchesSchema("schemas/get-products-schema.json")
                .assertAll();

        log.info("Schema test '{}' completed successfully", testData.getTestName());

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
