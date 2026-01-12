package com.rebelfoods.eatsure.tests.storeFront;

import static com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse.assertThat;
import static com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse.validateBasicStoreDetails;
import static com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse.validateBrandDetails;
import static com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse.validateCountrySpecification;
import static com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse.validateDeliveryOptions;
import static com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse.validateFeatureFlags;
import static com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse.validateLocationDetails;
import static com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse.validateResponseStructure;
import static com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse.validateResponseTime;
import static com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse.validateStoreStatus;
import static com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse.validateStoreType;
import static com.rebelfoods.eatsure.asserts.storeFront.VerifyGetStoreDataResponse.validateTaxes;

import org.testng.annotations.Test;

import com.rebelfoods.eatsure.api.storeFront.GetStoreDataAPI;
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

                validateBasicStoreDetails(response, testData);
                validateLocationDetails(response, testData);
                validateResponseTime(response);
                validateResponseStructure(response);
                validateStoreStatus(response, testData);
                validateBrandDetails(response, testData);
                validateTaxes(response);
                validateDeliveryOptions(response);
                validateCountrySpecification(response);
                validateFeatureFlags(response);
                validateStoreType(response, testData);

                log.info("All validations completed successfully for {} platform", clientOS);
        }

        @Test(description = "Verify AB test details are returned", dataProvider = "validStoreDataAndroid", dataProviderClass = StoreDataProvider.class, groups = {
                        "getStoreTests", "storeFrontRegression" }, enabled = false)
        public void testGetStoreDataABTestDetails(CLIENT_OS clientOS, StoreTestData testData) {
                Response response = GetStoreDataAPI.get(clientOS, testData.getLatitude(), testData.getLongitude());

                assertThat(response)
                                .statusCodeIs(200)
                                .hasABTestDetails()
                                .assertAll();
        }

}
