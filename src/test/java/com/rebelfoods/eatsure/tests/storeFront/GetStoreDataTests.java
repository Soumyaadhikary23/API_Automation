package com.rebelfoods.eatsure.tests.storeFront;

import static com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse.assertThat;

import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.storeFront.GetStoreDataAPI;
import com.rebelfoods.eatsure.constants.FrameworkConstants.CLIENT_OS;
import com.rebelfoods.eatsure.dataproviders.StoreDataProvider;
import com.rebelfoods.eatsure.pojo.testdata.storeFront.StoreTestData;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class GetStoreDataTests {

        @Test(description = "Verify get store data API with valid coordinates for Android", dataProvider = "validStoreDataAndroid", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataWithValidCoordinatesAndroid(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting test: testGetStoreDataWithValidCoordinatesAndroid for {} with lat: {}, long: {}", 
                        clientOS, testData.getLatitude(), testData.getLongitude());
                
                Response response = getStoreData(clientOS, testData);
                
                log.info("Validating response for store code: {}", testData.getExpectedStoreCode());
                assertThat(response)
                                .statusCodeIs(200)
                                .storesArrayIsNotNull()
                                .findStoreByCode(testData.getExpectedStoreCode())
                                .hasStoreId(testData.getExpectedStoreId())
                                .hasStoreName(testData.getExpectedStoreName())
                                .hasStoreCode(testData.getExpectedStoreCode())
                                .assertAll();
                
                log.info("Test completed successfully for Android platform");
        }
        
        @Step("Get store data for {clientOS} with coordinates lat: {testData.latitude}, long: {testData.longitude}")
        private Response getStoreData(CLIENT_OS clientOS, StoreTestData testData) {
                log.debug("Calling GetStoreDataAPI with clientOS: {}", clientOS);
                return GetStoreDataAPI.get(clientOS, testData.getLatitude(), testData.getLongitude());
        }

        @Test(description = "Verify get store data API with valid coordinates for iOS", dataProvider = "validStoreDataIOS", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataWithValidCoordinatesIOS(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting test: testGetStoreDataWithValidCoordinatesIOS for {} with lat: {}, long: {}", 
                        clientOS, testData.getLatitude(), testData.getLongitude());
                
                Response response = getStoreData(clientOS, testData);
                
                log.info("Validating store name and city for store code: {}", testData.getExpectedStoreCode());
                assertThat(response)
                                .statusCodeIs(200)
                                .storesArrayIsNotNull()
                                .findStoreByCode(testData.getExpectedStoreCode())
                                .hasStoreName(testData.getExpectedStoreName())
                                .hasCityName(testData.getExpectedCityName())
                                .assertAll();
                
                log.info("Test completed successfully for iOS platform");
        }

        @Test(description = "Verify get store data API with valid coordinates for Web", dataProvider = "validStoreDataWeb", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataWithValidCoordinatesWeb(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting test: testGetStoreDataWithValidCoordinatesWeb for {} with lat: {}, long: {}", 
                        clientOS, testData.getLatitude(), testData.getLongitude());
                
                Response response = getStoreData(clientOS, testData);
                
                log.info("Validating store status and rebel plus for store code: {}", testData.getExpectedStoreCode());
                assertThat(response)
                                .statusCodeIs(200)
                                .storesArrayIsNotNull()
                                .findStoreByCode(testData.getExpectedStoreCode())
                                .hasStoreStatus(testData.getExpectedStoreStatus())
                                .hasIsRebelPlus(testData.getExpectedIsRebelPlus())
                                .assertAll();
                
                log.info("Test completed successfully for Web platform");
        }

        @Test(description = "Verify store location details", dataProvider = "validStoreDataAndroid", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataLocationDetails(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting test: testGetStoreDataLocationDetails");
                
                Response response = getStoreData(clientOS, testData);
                
                log.info("Validating location details for store: {}", testData.getExpectedStoreCode());
                assertThat(response)
                                .statusCodeIs(200)
                                .findStoreByCode(testData.getExpectedStoreCode())
                                .hasLatitude(testData.getExpectedLatitude())
                                .hasLongitude(testData.getExpectedLongitude())
                                .hasLandmark(testData.getExpectedLandmark())
                                .hasCityId(testData.getExpectedCityId())
                                .assertAll();
                
                log.info("Location details validated successfully");
        }

        @Test(description = "Verify get store data API response time is acceptable", dataProvider = "validStoreDataAndroid", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataResponseTime(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting test: testGetStoreDataResponseTime");
                
                Response response = getStoreData(clientOS, testData);
                long responseTime = response.getTime();
                
                log.info("API response time: {} ms", responseTime);
                assertThat(response)
                                .statusCodeIs(200)
                                .responseTimeIsLessThan(5000L)
                                .assertAll();
                
                log.info("Response time validation passed");
        }

        @Test(description = "Verify get store data API response contains expected top-level fields", dataProvider = "validStoreDataAndroid", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataResponseStructure(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting test: testGetStoreDataResponseStructure");
                
                Response response = getStoreData(clientOS, testData);
                
                log.info("Validating response structure contains all required top-level fields");
                assertThat(response)
                                .statusCodeIs(200)
                                .hasResponseStructure()
                                .assertAll();
                
                log.info("Response structure validation passed");
        }

        @Test(description = "Verify store status details", dataProvider = "validStoreDataAndroid", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataStoreStatus(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting test: testGetStoreDataStoreStatus");
                
                Response response = getStoreData(clientOS, testData);
                
                log.info("Validating store status and service availability for store: {}", testData.getExpectedStoreCode());
                assertThat(response)
                                .statusCodeIs(200)
                                .findStoreByCode(testData.getExpectedStoreCode())
                                .hasStoreStatus(testData.getExpectedStoreStatus())
                                .hasPickupEnabled()
                                .hasTakeawayEnabled()
                                .hasDeliveryEnabled()
                                .hasDineInEnabled()
                                .assertAll();
                
                log.info("Store status validation passed");
        }

        @Test(description = "Verify brand details are present in store data", dataProvider = "validStoreDataAndroid", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataBrandDetails(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting test: testGetStoreDataBrandDetails");
                
                Response response = getStoreData(clientOS, testData);
                
                log.info("Validating brand details for store: {}", testData.getExpectedStoreCode());
                assertThat(response)
                                .statusCodeIs(200)
                                .findStoreByCode(testData.getExpectedStoreCode())
                                .hasBrandDetailsArray()
                                .assertAll();
                
                log.info("Brand details validation passed");
        }

        @Test(description = "Verify taxes are returned in response", dataProvider = "validStoreDataAndroid", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataTaxes(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting test: testGetStoreDataTaxes");
                
                Response response = getStoreData(clientOS, testData);
                
                log.info("Validating taxes in response");
                assertThat(response)
                                .statusCodeIs(200)
                                .hasTaxes()
                                .assertAll();
                
                log.info("Taxes validation passed");
        }

        @Test(description = "Verify available delivery options in response", dataProvider = "validStoreDataAndroid", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataDeliveryOptions(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting test: testGetStoreDataDeliveryOptions");
                
                Response response = getStoreData(clientOS, testData);
                
                log.info("Validating delivery options in response");
                assertThat(response)
                                .statusCodeIs(200)
                                .hasDeliveryOptions()
                                .assertAll();
                
                log.info("Delivery options validation passed");
        }

        @Test(description = "Verify country specification details", dataProvider = "validStoreDataAndroid", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataCountrySpecification(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting test: testGetStoreDataCountrySpecification");
                
                Response response = getStoreData(clientOS, testData);
                
                log.info("Validating country specification for India");
                assertThat(response)
                                .statusCodeIs(200)
                                .hasCountrySpecification("IND", "₹", "INR", "India", "Asia/Kolkata")
                                .assertAll();
                
                log.info("Country specification validation passed");
        }

        @Test(description = "Verify feature flags are present in response", dataProvider = "validStoreDataAndroid", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataFeatureFlags(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting test: testGetStoreDataFeatureFlags");
                
                Response response = getStoreData(clientOS, testData);

                log.info("Validating feature flags in response");
                assertThat(response)
                                .statusCodeIs(200)
                                .hasFeatureFlags()
                                .assertAll();
                
                log.info("Feature flags validation passed");
        }

        @Test(description = "Verify store type and quick commerce eligibility", dataProvider = "validStoreDataAndroid", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" })
        public void testGetStoreDataStoreType(CLIENT_OS clientOS, StoreTestData testData) {
                log.info("Starting test: testGetStoreDataStoreType");
                
                Response response = getStoreData(clientOS, testData);
                
                log.info("Validating store type and commerce eligibility for store: {}", testData.getExpectedStoreCode());
                assertThat(response)
                                .statusCodeIs(200)
                                .findStoreByCode(testData.getExpectedStoreCode())
                                .hasStoreType(testData.getExpectedStoreType())
                                .isNotQuickCommerceEligible()
                                .isNotQuickies()
                                .assertAll();
                
                log.info("Store type validation passed");
        }

        @Test(description = "Verify AB test details are returned", dataProvider = "validStoreDataAndroid",
                        dataProviderClass = StoreDataProvider.class, groups = {
                                "getStoreTests", "storeFrontRegression" },
                        enabled = false)
        public void testGetStoreDataABTestDetails(CLIENT_OS clientOS, StoreTestData testData) {
                Response response = GetStoreDataAPI.get(clientOS, testData.getLatitude(), testData.getLongitude());

                assertThat(response)
                                .statusCodeIs(200)
                                .hasABTestDetails()
                                .assertAll();
        }

}
