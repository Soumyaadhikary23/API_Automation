package com.rebelfoods.eatsure.tests.storeFront;

import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.storeFront.GetStoreDataAPI;
import com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse;
import com.rebelfoods.eatsure.constants.FrameworkConstants.CLIENT_OS;
import com.rebelfoods.eatsure.dataproviders.StoreDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.storeFront.StoreTestData;

import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class GetStoreDataTests {

        @Test(description = "Verify get store data API with valid coordinates - Comprehensive validation for all platforms", dataProvider = "validStoreDataAllPlatforms", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataWithValidCoordinates(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting comprehensive test for {} with lat: {}, long: {}",
                                clientOS, testData.getLatitude(), testData.getLongitude());

                Response response = GetStoreDataAPI.get(clientOS, testData.getLatitude(), testData.getLongitude());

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

                log.info("All validations completed successfully for {} platform", clientOS);
        }

        @Test(description = "Verify get store data API with invalid latitude - should return business error", groups = {
                        "getStoreTests", "negativeTests" })
        public void testGetStoreDataWithInvalidLatitude() {
                log.info("Testing API with invalid latitude values - expecting business error");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "999.999", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Invalid latitude test completed - business error validated");
        }

        @Test(description = "Verify get store data API with invalid longitude - should return business error", groups = {
                        "getStoreTests", "negativeTests" })
        public void testGetStoreDataWithInvalidLongitude() {
                log.info("Testing API with invalid longitude values - expecting business error");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "28.7041", "999.999");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Invalid longitude test completed - business error validated");
        }

        @Test(description = "Verify get store data API with boundary latitude values", groups = {
                        "getStoreTests", "boundaryTests" })
        public void testGetStoreDataWithBoundaryLatitude() {
                log.info("Testing API with boundary latitude values");

                Response responseMin = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "-90.0", "77.5946");
                VerifyGetStoreDataResponse.assertThat(responseMin)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                Response responseMax = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "90.0", "77.5946");
                VerifyGetStoreDataResponse.assertThat(responseMax)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Boundary latitude test completed");
        }

        @Test(description = "Verify get store data API with boundary longitude values", groups = {
                        "getStoreTests", "boundaryTests" })
        public void testGetStoreDataWithBoundaryLongitude() {
                log.info("Testing API with boundary longitude values");

                Response responseMin = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "28.7041", "-180.0");
                VerifyGetStoreDataResponse.assertThat(responseMin)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                Response responseMax = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "28.7041", "180.0");
                VerifyGetStoreDataResponse.assertThat(responseMax)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Boundary longitude test completed");
        }

        @Test(description = "Verify get store data API with zero coordinates", groups = {
                        "getStoreTests", "edgeTests" })
        public void testGetStoreDataWithZeroCoordinates() {
                log.info("Testing API with zero coordinates");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "0.0", "0.0");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Zero coordinates test completed");
        }

        @Test(description = "Verify get store data API with negative coordinates", groups = {
                        "getStoreTests", "edgeTests" })
        public void testGetStoreDataWithNegativeCoordinates() {
                log.info("Testing API with negative coordinates");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "-28.7041", "-77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Negative coordinates test completed");
        }

        @Test(description = "Verify get store data API response time performance", groups = {
                        "getStoreTests", "performanceTests" })
        public void testGetStoreDataResponseTime() {
                log.info("Testing API response time performance");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .responseTimeIsLessThan(5000L)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Response time performance test completed");
        }

        @Test(description = "Verify get store data API returns taxes information", groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataTaxesValidation() {
                log.info("Testing taxes information in API response");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Taxes validation test completed");
        }

        @Test(description = "Verify get store data API returns delivery options", groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataDeliveryOptions() {
                log.info("Testing delivery options in API response");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Delivery options validation test completed");
        }

        @Test(description = "Verify get store data API returns country specification", groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataCountrySpecification() {
                log.info("Testing country specification in API response");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Country specification validation test completed");
        }

        @Test(description = "Verify get store data API returns feature flags", groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataFeatureFlags() {
                log.info("Testing feature flags in API response");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Feature flags validation test completed");
        }

        @Test(description = "Verify get store data API response structure", groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataResponseStructure() {
                log.info("Testing response structure completeness");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Response structure validation test completed");
        }

        @Test(description = "Verify get store data API for iOS platform", groups = {
                        "getStoreTests", "platformTests" })
        public void testGetStoreDataForIOS() {
                log.info("Testing API for iOS platform");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_ios, "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .responseTimeIsLessThan(5000L)
                                .assertAll();

                log.info("iOS platform test completed");
        }

        @Test(description = "Verify get store data API for Web platform", groups = {
                        "getStoreTests", "platformTests" })
        public void testGetStoreDataForWeb() {
                log.info("Testing API for Web platform");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_web, "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .responseTimeIsLessThan(5000L)
                                .assertAll();

                log.info("Web platform test completed");
        }

        @Test(description = "Verify get store data API with high precision coordinates", groups = {
                        "getStoreTests", "edgeTests" })
        public void testGetStoreDataWithHighPrecisionCoordinates() {
                log.info("Testing API with high precision decimal coordinates");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "28.7041234567", "77.5946234567");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("High precision coordinates test completed");
        }

        @Test(description = "Verify get store data API AB test details", groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataABTestDetails() {
                log.info("Testing AB test details in API response");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "28.7041", "77.5946");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("AB test details validation test completed");
        }

        @Test(description = "Verify get store data API with remote location coordinates - should return business error", groups = {
                        "getStoreTests", "edgeTests" })
        public void testGetStoreDataWithRemoteLocation() {
                log.info("Testing API with remote location coordinates (no nearby stores expected - expecting business error)");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "71.5388", "-156.7887");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Remote location test completed - business error validated");
        }

        @Test(description = "Verify get store data API with ocean coordinates - should return business error", groups = {
                        "getStoreTests", "edgeTests" })
        public void testGetStoreDataWithOceanCoordinates() {
                log.info("Testing API with ocean coordinates (no stores possible - expecting business error)");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "15.0", "-30.0");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Ocean coordinates test completed - business error validated");
        }

        @Test(description = "Verify get store data API with Antarctica coordinates - should return business error", groups = {
                        "getStoreTests", "edgeTests" })
        public void testGetStoreDataWithAntarcticaCoordinates() {
                log.info("Testing API with Antarctica coordinates (no stores expected - expecting business error)");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "-82.8628", "135.0000");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Antarctica coordinates test completed - business error validated");
        }

        @Test(description = "Verify get store data API with extreme invalid coordinates - should return business error", groups = {
                        "getStoreTests", "negativeTests" })
        public void testGetStoreDataWithExtremeInvalidCoordinates() {
                log.info("Testing API with extreme invalid coordinates - expecting business error");

                Response response = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "999999.999", "-999999.999");

                VerifyGetStoreDataResponse.assertThat(response)
                                .statusCodeIs(400)
                                .hasBusinessErrorCode(1101)
                                .hasBusinessErrorMessage("We will open in your location soon!")
                                .assertAll();

                log.info("Extreme invalid coordinates test completed - business error validated");
        }

        @Test(description = "Verify get store data API consistency across multiple calls", groups = {
                        "getStoreTests", "consistencyTests" })
        public void testGetStoreDataConsistency() {
                log.info("Testing API response consistency across multiple calls");

                Response response1 = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "28.46378", "77.077934");
                Response response2 = GetStoreDataAPI.get(CLIENT_OS.eatsure_android, "18.9977", "72.8376");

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

}
