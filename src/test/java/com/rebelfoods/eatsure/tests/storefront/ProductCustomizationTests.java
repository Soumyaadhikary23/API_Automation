package com.rebelfoods.eatsure.tests.storefront;

import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.storeFront.ProductCustomizationAPI;
import com.rebelfoods.eatsure.asserts.mami.VerifyProductCustomizationResponse;
import com.rebelfoods.eatsure.dataproviders.ProductCustomizationDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.mami.ProductCustomizationTestData;

import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Feature("Get Product Customization - API tests[/v3/products/product_customization_api.json]")
@Slf4j
@Test(groups = {"RegressionTest", "storeFrontRegression", "mamiRegression", "productCustomizationTests"})
public class ProductCustomizationTests {

    @Test(description = "Verify product customization returns correct customization groups across platforms",
            dataProvider = "mustHaveProductCustomizationData", dataProviderClass = ProductCustomizationDataProvider.class,
            groups = {"mamiRegression", "Smoke", "productCustomizationTests"})
    @Severity(SeverityLevel.CRITICAL)
    public void testWithValidData(ProductCustomizationTestData testData) {
        log.info("=== Must-Have: {} ===", testData.getTestName());

        Response response = ProductCustomizationAPI.getProductCustomization(
                testData.getProductId(), testData.getStoreId(), testData.getBrandId(),
                testData.getAppVersion(), testData.getDeviceId(), testData.getClientOs());

        VerifyProductCustomizationResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode())
                .responseTimeIsLessThan(5000L)
                .hasCustomisationsGroupsArray()
                .hasPersonalizedCustomizationArray()
                .hasChildCustomizationGroupsArray()
                .customisationsGroupsCountIs(testData.getExpectedCustomisationsGroupsCount())
                .personalizedCustomizationCountIs(testData.getExpectedPersonalizedCustomizationCount())
                .childCustomizationGroupsCountIs(testData.getExpectedChildCustomizationGroupsCount())
                .childCustomizationGroupsHaveRequiredFields()
                .customizationsHaveRequiredFields()
                .allCustomizationPricesAreValid()
                .allCustomizationIsVegFlagsAreValid();

        if (testData.getExpectedCustomizationGroupName() != null) {
            VerifyProductCustomizationResponse.assertThat(response)
                    .firstChildCustomizationGroupNameIs(testData.getExpectedCustomizationGroupName())
                    .firstChildCustomizationGroupMinSelectionIs(testData.getExpectedCustomizationMinSelection())
                    .firstChildCustomizationGroupMaxSelectionIs(testData.getExpectedCustomizationMaxSelection())
                    .firstCustomizationNameIs(testData.getExpectedCustomizationName())
                    .firstCustomizationPriceIs(testData.getExpectedCustomizationPrice())
                    .firstCustomizationIsVegIs(testData.getExpectedCustomizationIsVeg());
        }

        VerifyProductCustomizationResponse.assertThat(response).assertAll();

        log.info("Must-Have test '{}' completed successfully", testData.getTestName());
    }

    @Test(description = "Verify product customization secondary fields and optional objects across platforms",
            dataProvider = "goodToHaveProductCustomizationData", dataProviderClass = ProductCustomizationDataProvider.class,
            groups = {"mamiRegression", "productCustomizationTests"})
    @Severity(SeverityLevel.NORMAL)
    public void testGoodToHaveValidations(ProductCustomizationTestData testData) {
        log.info("=== Good-to-Have: {} ===", testData.getTestName());

        Response response = ProductCustomizationAPI.getProductCustomization(
                testData.getProductId(), testData.getStoreId(), testData.getBrandId(),
                testData.getAppVersion(), testData.getDeviceId(), testData.getClientOs());

        VerifyProductCustomizationResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode())
                .hasCustomisationsGroupsArray()
                .hasPersonalizedCustomizationArray()
                .hasChildCustomizationGroupsArray()
                .customisationsGroupsCountIs(testData.getExpectedCustomisationsGroupsCount())
                .personalizedCustomizationCountIs(testData.getExpectedPersonalizedCustomizationCount())
                .childCustomizationGroupsCountIs(testData.getExpectedChildCustomizationGroupsCount())
                .childCustomizationGroupsHaveRequiredFields()
                .customizationsHaveRequiredFields()
                .allCustomizationPricesAreValid()
                .allCustomizationIsVegFlagsAreValid()
                .assertAll();

        log.info("Good-to-Have test '{}' completed successfully", testData.getTestName());
    }

    @Test(description = "Verify product customization with invalid/edge-case parameters",
            dataProvider = "negativeProductCustomizationData", dataProviderClass = ProductCustomizationDataProvider.class,
            groups = {"mamiRegression", "productCustomizationTests", "NegativeTests"})
    @Severity(SeverityLevel.NORMAL)
    public void testNegativeScenarios(ProductCustomizationTestData testData) {
        log.info("=== Negative: {} ===", testData.getTestName());

        Response response = ProductCustomizationAPI.getProductCustomization(
                testData.getProductId(), testData.getStoreId(), testData.getBrandId(),
                testData.getAppVersion(), testData.getDeviceId(), testData.getClientOs());

        VerifyProductCustomizationResponse verifyResponse = VerifyProductCustomizationResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode());

        if (Boolean.TRUE.equals(testData.getValidateResponseBody())) {
            if (testData.getExpectedErrorMessage() != null) {
                verifyResponse.hasBusinessErrorMessage(testData.getExpectedErrorMessage());
            } else {
                verifyResponse
                        .hasCustomisationsGroupsArray()
                        .hasPersonalizedCustomizationArray()
                        .hasChildCustomizationGroupsArray()
                        .customisationsGroupsCountIs(testData.getExpectedCustomisationsGroupsCount())
                        .personalizedCustomizationCountIs(testData.getExpectedPersonalizedCustomizationCount())
                        .childCustomizationGroupsCountIs(testData.getExpectedChildCustomizationGroupsCount());
            }
        }

        verifyResponse.assertAll();

        log.info("Negative test '{}' completed successfully", testData.getTestName());
    }

    @Test(description = "Verify product customization response matches JSON schema across platforms",
            dataProvider = "schemaProductCustomizationData", dataProviderClass = ProductCustomizationDataProvider.class,
            groups = {"mamiRegression", "productCustomizationTests", "schemaValidation"})
    @Severity(SeverityLevel.CRITICAL)
    public void testSchemaValidation(ProductCustomizationTestData testData) {
        log.info("=== Schema: {} ===", testData.getTestName());

        Response response = ProductCustomizationAPI.getProductCustomization(
                testData.getProductId(), testData.getStoreId(), testData.getBrandId(),
                testData.getAppVersion(), testData.getDeviceId(), testData.getClientOs());

        VerifyProductCustomizationResponse.assertThat(response)
                .statusCodeIs(testData.getExpectedStatusCode())
                .matchesSchema("schemas/product-customization-schema.json")
                .assertAll();

        log.info("Schema test '{}' completed successfully", testData.getTestName());
    }

}
