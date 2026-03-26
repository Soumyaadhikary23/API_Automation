package com.rebelfoods.eatsure.tests.storefront;

import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.storefront.ProductDetailsAPI;
import com.rebelfoods.eatsure.asserts.mami.VerifyProductDetailsResponse;
import com.rebelfoods.eatsure.dataproviders.ProductDetailsDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.mami.ProductDetailsTestData;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Feature("Get Product Details - API tests[/v3/products/get_details.json]")
@Slf4j
@Test(groups = {"RegressionTest", "storeFrontRegression", "getProductDetails"})
public class ProductDetailsTests {

    @Test(description = "Verify product details returns correct product information with all required fields",
            dataProvider = "mustHaveProductDetailsData", dataProviderClass = ProductDetailsDataProvider.class,
            groups = {"mamiRegression", "Smoke", "productDetailsTests"})
    @Severity(SeverityLevel.CRITICAL)
    public void testProductDetailsWithValidData(ProductDetailsTestData testData) {
        log.info("=== Must-Have: {} ===", testData.getTestName());

        Response response = ProductDetailsAPI.get(testData.getProductId(), testData.getBrandId(),
                testData.getStoreId(), testData.getIsMetadataRequired(),
                testData.getClientOs(), testData.getDeviceId());

        VerifyProductDetailsResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode())
                .responseTimeIsLessThan(5000L)
                .hasRequiredFields()
                .productIdIs(testData.getExpectedProductId())
                .productNameIs(testData.getExpectedProductName())
                .brandIdIs(testData.getExpectedBrandId())
                .storeIdIs(testData.getExpectedStoreId())
                .isVegIs(testData.getExpectedIsVeg())
                .isAvailableIs(testData.getExpectedIsAvailable())
                .isActiveIs(testData.getExpectedIsActive())
                .priceIs(testData.getExpectedPrice())
                .priceIsValid()
                .isVegIsValid()
                .isAvailableIsValid()
                .isActiveIsValid()
                .hasDetailsObject()
                .hasBrandDetailsObject()
                .brandNameIs(testData.getExpectedBrandName())
                .brandDetailsBrandIdIs(testData.getExpectedBrandId())
                .assertAll();

        log.info("Must-Have test '{}' completed successfully", testData.getTestName());
    }

    @Test(description = "Verify product details optional fields like rating, promo_tags, offer_tags, brand_details",
            dataProvider = "goodToHaveProductDetailsData", dataProviderClass = ProductDetailsDataProvider.class,
            groups = {"mamiRegression", "productDetailsTests"})
    @Severity(SeverityLevel.NORMAL)
    public void testProductDetailsGoodToHaveValidations(ProductDetailsTestData testData) {
        log.info("=== Good-to-Have: {} ===", testData.getTestName());

        Response response = ProductDetailsAPI.get(testData.getProductId(), testData.getBrandId(),
                testData.getStoreId(), testData.getIsMetadataRequired(),
                testData.getClientOs(), testData.getDeviceId());

        VerifyProductDetailsResponse verifyResponse = VerifyProductDetailsResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode());

        if (testData.getExpectedRating() != null) {
            verifyResponse.ratingIs(testData.getExpectedRating());
        }

        if (testData.getExpectedProductId() != null) {
            verifyResponse.productIdIs(testData.getExpectedProductId());
        }

        if (testData.getExpectedBrandName() != null) {
            verifyResponse
                    .hasBrandDetailsObject()
                    .brandNameIs(testData.getExpectedBrandName())
                    .brandDetailsBrandIdIs(testData.getExpectedBrandId());
        }

        verifyResponse
                .hasPromoTagsArray()
                .hasOfferTagsArray()
                .assertAll();

        log.info("Good-to-Have test '{}' completed successfully", testData.getTestName());
    }

    @Test(description = "Verify product details with invalid/edge-case parameters",
            dataProvider = "negativeProductDetailsData", dataProviderClass = ProductDetailsDataProvider.class,
            groups = {"mamiRegression", "productDetailsTests", "NegativeTests"})
    @Severity(SeverityLevel.NORMAL)
    public void testProductDetailsNegativeScenarios(ProductDetailsTestData testData) {
        log.info("=== Negative: {} ===", testData.getTestName());

        Response response = ProductDetailsAPI.get(testData.getProductId(), testData.getBrandId(),
                testData.getStoreId(), testData.getIsMetadataRequired(),
                testData.getClientOs(), testData.getDeviceId());

        VerifyProductDetailsResponse verifyResponse = VerifyProductDetailsResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode());

        if (Boolean.TRUE.equals(testData.getValidateResponseBody())) {
            if (testData.getExpectedStatusCode() == 400) {
                verifyResponse.hasErrorMessage(testData.getExpectedErrorMessage());
            } else if (testData.getExpectedStatusCode() == 200) {
                if (testData.getExpectedIsAvailable() != null) {
                    verifyResponse.isAvailableIs(testData.getExpectedIsAvailable());
                }
                if (testData.getExpectedIsActive() != null) {
                    verifyResponse.isActiveIs(testData.getExpectedIsActive());
                }
            }
        }

        verifyResponse.assertAll();

        log.info("Negative test '{}' completed successfully", testData.getTestName());
    }

    @Test(description = "Verify product details response matches JSON schema across platforms",
            dataProvider = "schemaProductDetailsData", dataProviderClass = ProductDetailsDataProvider.class,
            groups = {"mamiRegression", "productDetailsTests", "schemaValidation"})
    @Severity(SeverityLevel.CRITICAL)
    public void testProductDetailsSchemaValidation(ProductDetailsTestData testData) {
        log.info("=== Schema: {} ===", testData.getTestName());

        Response response = ProductDetailsAPI.get(testData.getProductId(), testData.getBrandId(),
                testData.getStoreId(), testData.getIsMetadataRequired(),
                testData.getClientOs(), testData.getDeviceId());

        VerifyProductDetailsResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode())
                .matchesSchema("schemas/product-details-schema.json")
                .assertAll();

        log.info("Schema test '{}' completed successfully", testData.getTestName());
    }

}
