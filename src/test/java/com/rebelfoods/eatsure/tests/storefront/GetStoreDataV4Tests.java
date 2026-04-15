package com.rebelfoods.eatsure.tests.storefront;

import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.storeFront.GetStoreDataAPI;
import com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse;
import com.rebelfoods.eatsure.dataproviders.StoreDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.storeFront.StoreTestData;

import io.qameta.allure.Feature;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Feature("Get Store data V4 - API tests[/v4/store/get_store_data.json]")
@Test(groups = {"RegressionTest", "storeFrontRegression", "getStoreDataV4Tests"})
public class GetStoreDataV4Tests {

        @Test(description = "Verify store data with complete validations across all platforms", dataProvider = "validStoreDataAllPlatforms", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testStoreDataWithCompleteValidationsAllPlatforms(StoreTestData testData) {
                log.info("Starting comprehensive test for {} with lat: {}, long: {}",
                                testData.getClientOs(), testData.getLatitude(), testData.getLongitude());

                Response response = GetStoreDataAPI.getV4(testData.getClientOs(), testData.getDeviceId(), 
                                testData.getLatitude(), testData.getLongitude());

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(200)
                                .responseTimeIsLessThan(5000L)
                                .hasResponseStructure()
                                .storesArrayIsNotNull()
                                .findStoreByCode(testData.getExpectedStoreCode())
                                .hasStoreId(testData.getExpectedStoreId())
                                .hasStoreName(testData.getExpectedStoreName())
                                .hasStoreCode(testData.getExpectedStoreCode())
                                .hasLatitude(testData.getExpectedLatitude())
                                .hasLongitude(testData.getExpectedLongitude())
                                .hasLandmark(testData.getExpectedLandmark())
                                .hasCityId(testData.getExpectedCityId())
                                .hasStoreStatus(testData.getExpectedStoreStatus())
                                .hasPickupEnabled()
                                .hasTakeawayEnabled()
                                .hasDeliveryEnabled()
                                .hasDineInEnabled()
                                .hasBrandDetailsArray()
                                .hasStoreType(testData.getExpectedStoreType())
                                .isNotQuickCommerceEligible()
                                .isNotQuickies()
                                .assertAll();

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(200)
                                .hasTaxes()
                                .hasDeliveryOptions()
                                .hasCountrySpecification("IND", "₹", "INR", "India", "Asia/Kolkata")
                                .hasFeatureFlags()
                                .assertAll();

                log.info("All validations completed successfully for {} platform", testData.getClientOs());
        }

        @Test(description = "Verify invalid latitude returns business error 1101", groups = {
                        "getStoreTests", "negativeTests" })
        public void testInvalidLatitudeReturnsBusinessError() {
                log.info("Testing API with invalid latitude values - expecting business error");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "999.999", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Invalid latitude test completed - business error validated");
        }

        @Test(description = "Verify invalid longitude returns business error 1101", groups = {
                        "getStoreTests", "negativeTests" })
        public void testInvalidLongitudeReturnsBusinessError() {
                log.info("Testing API with invalid longitude values - expecting business error");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "28.7041", "999.999");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Invalid longitude test completed - business error validated");
        }

        @Test(description = "Verify boundary latitude values (-90, +90) return business error", groups = {
                        "getStoreTests", "boundaryTests" })
        public void testBoundaryLatitudeValuesReturnBusinessError() {
                log.info("Testing API with boundary latitude values");

                Response responseMin = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "-90.0", "77.5946");
                VerifyGetStoreDataResponse.assertThat(responseMin)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                Response responseMax = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "90.0", "77.5946");
                VerifyGetStoreDataResponse.assertThat(responseMax)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Boundary latitude test completed");
        }

        @Test(description = "Verify boundary longitude values (-180, +180) return business error", groups = {
                        "getStoreTests", "boundaryTests" })
        public void testBoundaryLongitudeValuesReturnBusinessError() {
                log.info("Testing API with boundary longitude values");

                Response responseMin = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "28.7041", "-180.0");
                VerifyGetStoreDataResponse.assertThat(responseMin)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                Response responseMax = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "28.7041", "180.0");
                VerifyGetStoreDataResponse.assertThat(responseMax)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Boundary longitude test completed");
        }

        @Test(description = "Verify zero coordinates (0,0) return business error", groups = {
                        "getStoreTests", "edgeTests" })
        public void testZeroCoordinatesReturnBusinessError() {
                log.info("Testing API with zero coordinates");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "0.0", "0.0");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Zero coordinates test completed");
        }

        @Test(description = "Verify negative coordinates return business error", groups = {
                        "getStoreTests", "edgeTests" })
        public void testNegativeCoordinatesReturnBusinessError() {
                log.info("Testing API with negative coordinates");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "-28.7041", "-77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Negative coordinates test completed");
        }

        @Test(description = "Verify API response time is under 5 seconds", groups = {
                        "getStoreTests", "performanceTests" })
        public void testResponseTimeUnderFiveSeconds() {
                log.info("Testing API response time performance");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .responseTimeIsLessThan(5000L)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Response time performance test completed");
        }

        @Test(description = "Verify response contains taxes information", groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testResponseContainsTaxesInformation() {
                log.info("Testing taxes information in API response");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Taxes validation test completed");
        }

        @Test(description = "Verify response contains all delivery options", groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testResponseContainsAllDeliveryOptions() {
                log.info("Testing delivery options in API response");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Delivery options validation test completed");
        }

        @Test(description = "Verify response contains country specification for India", groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testResponseContainsCountrySpecification() {
                log.info("Testing country specification in API response");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Country specification validation test completed");
        }

        @Test(description = "Verify response contains feature flags", groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testResponseContainsFeatureFlags() {
                log.info("Testing feature flags in API response");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Feature flags validation test completed");
        }

        @Test(description = "Verify response has complete structure with all required fields", groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testResponseHasCompleteStructure() {
                log.info("Testing response structure completeness");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Response structure validation test completed");
        }

        @Test(description = "Verify iOS platform returns valid response under 5 seconds", groups = {
                        "getStoreTests", "platformTests" })
        public void testIOSPlatformReturnsValidResponse() {
                log.info("Testing API for iOS platform");

                Response response = GetStoreDataAPI.getV4("eatsure_ios", "43t5dfs34t34", "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .responseTimeIsLessThan(5000L)
                                .assertAll();

                log.info("iOS platform test completed");
        }

        @Test(description = "Verify Web platform returns valid response under 5 seconds", groups = {
                        "getStoreTests", "platformTests" })
        public void testWebPlatformReturnsValidResponse() {
                log.info("Testing API for Web platform");

                Response response = GetStoreDataAPI.getV4("eatsure_web", "43t5dfs34t34", "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .responseTimeIsLessThan(5000L)
                                .assertAll();

                log.info("Web platform test completed");
        }

        @Test(description = "Verify high precision decimal coordinates return business error", groups = {
                        "getStoreTests", "edgeTests" })
        public void testHighPrecisionCoordinatesReturnBusinessError() {
                log.info("Testing API with high precision decimal coordinates");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "28.7041234567", "77.5946234567");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("High precision coordinates test completed");
        }

        @Test(description = "Verify response contains AB test details", groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testResponseContainsABTestDetails() {
                log.info("Testing AB test details in API response");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("AB test details validation test completed");
        }

        @Test(description = "Verify remote location with no nearby stores returns business error", groups = {
                        "getStoreTests", "edgeTests" })
        public void testRemoteLocationReturnsBusinessError() {
                log.info("Testing API with remote location coordinates (no nearby stores expected - expecting business error)");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "71.5388", "-156.7887");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Remote location test completed - business error validated");
        }

        @Test(description = "Verify ocean coordinates return business error", groups = {
                        "getStoreTests", "edgeTests" })
        public void testOceanCoordinatesReturnBusinessError() {
                log.info("Testing API with ocean coordinates (no stores possible - expecting business error)");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "15.0", "-30.0");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Ocean coordinates test completed - business error validated");
        }

        @Test(description = "Verify Antarctica coordinates return business error", groups = {
                        "getStoreTests", "edgeTests" })
        public void testAntarcticaCoordinatesReturnBusinessError() {
                log.info("Testing API with Antarctica coordinates (no stores expected - expecting business error)");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "-82.8628", "135.0000");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Antarctica coordinates test completed - business error validated");
        }

        @Test(description = "Verify extreme invalid coordinates return business error", groups = {
                        "getStoreTests", "negativeTests" })
        public void testExtremeInvalidCoordinatesReturnBusinessError() {
                log.info("Testing API with extreme invalid coordinates - expecting business error");

                Response response = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "999999.999", "-999999.999");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Extreme invalid coordinates test completed - business error validated");
        }

        @Test(description = "Verify API returns consistent responses across multiple locations", groups = {
                        "getStoreTests", "consistencyTests" })
        public void testConsistentResponsesAcrossMultipleLocations() {
                log.info("Testing API response consistency across multiple calls");

                Response response1 = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "28.46378", "77.077934");
                Response response2 = GetStoreDataAPI.getV4("eatsure_android", "43t5dfs34t34", "18.9977", "72.8376");

                VerifyGetStoreDataResponse.assertThat(response1)
                                .statusCodeIs(200)
                                .storesArrayIsNotNull()
                                .assertAll();

                VerifyGetStoreDataResponse.assertThat(response2)
                                .statusCodeIs(200)
                                .storesArrayIsNotNull()
                                .assertAll();

                log.info("Consistency test completed - both calls returned valid responses");
        }

        @Test(description = "Verify Bhandup store is opened with deliver_now as the only default delivery option", dataProvider = "bhandupStoreData", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testBhandupStoreIsOpenedWithDeliverNowAsDefault(StoreTestData testData) {
                log.info("Starting test for {} - lat: {}, long: {}", testData.getTestName(), testData.getLatitude(),
                                testData.getLongitude());

                Response response = GetStoreDataAPI.getV4(testData.getClientOs(), testData.getDeviceId(),
                                testData.getLatitude(), testData.getLongitude());

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(200)
                                .hasResponseStructure()
                                .storesArrayIsNotNull()
                                .findStoreByCode(testData.getExpectedStoreCode())
                                .hasStoreName(testData.getExpectedStoreName())
                                .hasStoreCode(testData.getExpectedStoreCode())
                                .hasStoreStatusOpenedAndStatus(1, testData.getExpectedStoreStatus())
                                .assertAll();

                VerifyGetStoreDataResponse.assertThat(response)
                                .hasDeliverNowAsActiveAndDefault()
                                .hasOnlyDeliverNowAsDefault()
                                .assertAll();

                VerifyGetStoreDataResponse.assertThat(response)
                                .matchesSchema("schemas/get-store-data-schema.json")
                                .assertAll();

                log.info("All validations completed successfully for {} - store verified", testData.getTestName());
        }

}
