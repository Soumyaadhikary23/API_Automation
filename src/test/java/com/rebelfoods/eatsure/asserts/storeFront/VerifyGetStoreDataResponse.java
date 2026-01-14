package com.rebelfoods.eatsure.asserts.storeFront;

import java.util.List;
import java.util.Map;

import com.rebelfoods.eatsure.asserts.VerifyResponse;
import com.rebelfoods.eatsure.pojo.testdata.storeFront.StoreTestData;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class VerifyGetStoreDataResponse extends VerifyResponse<VerifyGetStoreDataResponse> {

    private Map<String, Object> currentStore;

    public VerifyGetStoreDataResponse(Response response) {
        super(VerifyGetStoreDataResponse.class, response);
    }

    public static VerifyGetStoreDataResponse assertThat(Response response) {
        return new VerifyGetStoreDataResponse(response);
    }

    public VerifyGetStoreDataResponse storesArrayIsNotNull() {
        softAssertions.assertThat(response.jsonPath().getList("stores"))
                .describedAs("stores array")
                .isNotNull();
        return this;
    }

    public VerifyGetStoreDataResponse hasBusinessErrorCode(Integer expectedErrorCode) {
        softAssertions.assertThat(response.jsonPath().getInt("business_error_code"))
                .describedAs("business_error_code")
                .isEqualTo(expectedErrorCode);
        return this;
    }

    public VerifyGetStoreDataResponse hasBusinessErrorMessage(String expectedErrorMessage) {
        softAssertions.assertThat(response.jsonPath().getString("message"))
                .describedAs("business error message")
                .isEqualTo(expectedErrorMessage);
        return this;
    }

    public VerifyGetStoreDataResponse storesArrayIsEmpty() {
        List<Object> stores = response.jsonPath().getList("stores");
        softAssertions.assertThat(stores)
                .describedAs("stores array")
                .isNotNull()
                .isEmpty();
        return this;
    }

    public VerifyGetStoreDataResponse findStoreByCode(String storeCode) {
        List<Map<String, Object>> stores = response.jsonPath().getList("stores");
        softAssertions.assertThat(stores)
                .describedAs("stores array")
                .isNotNull()
                .isNotEmpty();

        this.currentStore = stores.stream()
                .filter(store -> storeCode.equals(store.get("store_code")))
                .findFirst()
                .orElse(null);

        softAssertions.assertThat(currentStore)
                .describedAs("Store with code: " + storeCode)
                .isNotNull();
        return this;
    }

    public VerifyGetStoreDataResponse hasStoreId(Integer expectedStoreId) {
        if (expectedStoreId != null && currentStore != null) {
            softAssertions.assertThat(currentStore.get("store_id"))
                    .describedAs("store_id")
                    .isEqualTo(expectedStoreId);
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasStoreName(String expectedStoreName) {
        if (expectedStoreName != null && currentStore != null) {
            softAssertions.assertThat(currentStore.get("name"))
                    .describedAs("store name")
                    .isEqualTo(expectedStoreName);
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasStoreCode(String expectedStoreCode) {
        if (expectedStoreCode != null && currentStore != null) {
            softAssertions.assertThat(currentStore.get("store_code"))
                    .describedAs("store_code")
                    .isEqualTo(expectedStoreCode);
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasCityName(String expectedCityName) {
        if (expectedCityName != null && currentStore != null) {
            Map<String, Object> location = (Map<String, Object>) currentStore.get("location");
            softAssertions.assertThat(location)
                    .describedAs("location object")
                    .isNotNull();
            if (location != null) {
                softAssertions.assertThat(location.get("city_name"))
                        .describedAs("city_name")
                        .isEqualTo(expectedCityName);
            }
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasCityId(Integer expectedCityId) {
        if (expectedCityId != null && currentStore != null) {
            Map<String, Object> location = (Map<String, Object>) currentStore.get("location");
            if (location != null) {
                softAssertions.assertThat(location.get("city_id"))
                        .describedAs("city_id")
                        .isEqualTo(expectedCityId);
            }
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasLatitude(Double expectedLatitude) {
        if (expectedLatitude != null && currentStore != null) {
            Map<String, Object> location = (Map<String, Object>) currentStore.get("location");
            if (location != null) {
                Object lat = location.get("latitude");
                softAssertions.assertThat(lat)
                        .describedAs("latitude")
                        .isEqualTo(expectedLatitude.floatValue());
            }
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasLongitude(Double expectedLongitude) {
        if (expectedLongitude != null && currentStore != null) {
            Map<String, Object> location = (Map<String, Object>) currentStore.get("location");
            if (location != null) {
                Object lng = location.get("longitude");
                softAssertions.assertThat(lng)
                        .describedAs("longitude")
                        .isEqualTo(expectedLongitude.floatValue());
            }
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasLandmark(String expectedLandmark) {
        if (expectedLandmark != null && currentStore != null) {
            Map<String, Object> location = (Map<String, Object>) currentStore.get("location");
            if (location != null) {
                softAssertions.assertThat(location.get("landmark"))
                        .describedAs("landmark")
                        .isEqualTo(expectedLandmark);
            }
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasStoreType(String expectedStoreType) {
        if (expectedStoreType != null && currentStore != null) {
            softAssertions.assertThat(currentStore.get("store_type"))
                    .describedAs("store_type")
                    .isEqualTo(expectedStoreType);
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasIsRebelPlus(Integer expectedIsRebelPlus) {
        if (expectedIsRebelPlus != null && currentStore != null) {
            softAssertions.assertThat(currentStore.get("is_rebel_plus"))
                    .describedAs("is_rebel_plus")
                    .isEqualTo(expectedIsRebelPlus);
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasStoreStatus(String expectedStoreStatus) {
        if (expectedStoreStatus != null && currentStore != null) {
            Map<String, Object> storeStatus = (Map<String, Object>) currentStore.get("store_status");
            if (storeStatus != null) {
                softAssertions.assertThat(storeStatus.get("status"))
                        .describedAs("store_status.status")
                        .isEqualTo(expectedStoreStatus);
            }
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasIsOpened(Integer expectedIsOpened) {
        if (expectedIsOpened != null && currentStore != null) {
            Map<String, Object> storeStatus = (Map<String, Object>) currentStore.get("store_status");
            if (storeStatus != null) {
                softAssertions.assertThat(storeStatus.get("is_opened"))
                        .describedAs("store_status.is_opened")
                        .isEqualTo(expectedIsOpened);
            }
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasPickupEnabled() {
        if (currentStore != null) {
            Map<String, Object> storeStatus = (Map<String, Object>) currentStore.get("store_status");
            if (storeStatus != null) {
                softAssertions.assertThat(storeStatus.get("pickup"))
                        .describedAs("store_status.pickup")
                        .isEqualTo(1);
            }
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasTakeawayEnabled() {
        if (currentStore != null) {
            Map<String, Object> storeStatus = (Map<String, Object>) currentStore.get("store_status");
            if (storeStatus != null) {
                softAssertions.assertThat(storeStatus.get("takeaway"))
                        .describedAs("store_status.takeaway")
                        .isEqualTo(1);
            }
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasDeliveryEnabled() {
        if (currentStore != null) {
            Map<String, Object> storeStatus = (Map<String, Object>) currentStore.get("store_status");
            if (storeStatus != null) {
                softAssertions.assertThat(storeStatus.get("delivery"))
                        .describedAs("store_status.delivery")
                        .isEqualTo(1);
            }
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasDineInEnabled() {
        if (currentStore != null) {
            Map<String, Object> storeStatus = (Map<String, Object>) currentStore.get("store_status");
            if (storeStatus != null) {
                softAssertions.assertThat(storeStatus.get("dine_in"))
                        .describedAs("store_status.dine_in")
                        .isEqualTo(1);
            }
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasBrandDetailsArray() {
        if (currentStore != null) {
            List<Map<String, Object>> brandDetails = (List<Map<String, Object>>) currentStore.get("brand_details");
            softAssertions.assertThat(brandDetails)
                    .describedAs("brand_details")
                    .isNotNull();
        }
        return this;
    }

    public VerifyGetStoreDataResponse isNotQuickCommerceEligible() {
        if (currentStore != null) {
            softAssertions.assertThat(currentStore.get("is_quick_commerce_eligible"))
                    .describedAs("is_quick_commerce_eligible")
                    .isEqualTo(false);
        }
        return this;
    }

    public VerifyGetStoreDataResponse isNotQuickies() {
        if (currentStore != null) {
            softAssertions.assertThat(currentStore.get("is_quickies"))
                    .describedAs("is_quickies")
                    .isEqualTo(false);
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasTaxes() {
        List<Map<String, Object>> taxes = response.jsonPath().getList("taxes");
        softAssertions.assertThat(taxes)
                .describedAs("taxes array")
                .isNotNull()
                .isNotEmpty();
        if (taxes != null && !taxes.isEmpty()) {
            softAssertions.assertThat(taxes.get(0))
                    .describedAs("taxes[0]")
                    .containsKeys("value", "tax_category", "name", "code");
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasDeliveryOptions() {
        Map<String, Object> deliveryOptions = response.jsonPath().getMap("available_delivery_options");
        softAssertions.assertThat(deliveryOptions)
                .describedAs("available_delivery_options")
                .isNotNull()
                .containsKeys("deliver_now", "deliver_later", "takeaway", "dine_in", "quick_commerce");
        return this;
    }

    public VerifyGetStoreDataResponse hasCountrySpecification(String isoCode, String currencySymbol,
            String currencyCode, String countryName, String timeZone) {
        Map<String, Object> countrySpec = response.jsonPath().getMap("country_specification");
        softAssertions.assertThat(countrySpec)
                .describedAs("country_specification")
                .isNotNull();
        if (countrySpec != null) {
            softAssertions.assertThat(countrySpec.get("iso_country_code"))
                    .describedAs("iso_country_code")
                    .isEqualTo(isoCode);
            softAssertions.assertThat(countrySpec.get("currency_symbol"))
                    .describedAs("currency_symbol")
                    .isEqualTo(currencySymbol);
            softAssertions.assertThat(countrySpec.get("currency_code"))
                    .describedAs("currency_code")
                    .isEqualTo(currencyCode);
            softAssertions.assertThat(countrySpec.get("country_name"))
                    .describedAs("country_name")
                    .isEqualTo(countryName);
            softAssertions.assertThat(countrySpec.get("time_zone"))
                    .describedAs("time_zone")
                    .isEqualTo(timeZone);
        }
        return this;
    }

    public VerifyGetStoreDataResponse hasFeatureFlags() {
        Map<String, Object> featureFlags = response.jsonPath().getMap("feature_flags");
        softAssertions.assertThat(featureFlags)
                .describedAs("feature_flags")
                .isNotNull();
        return this;
    }

    public VerifyGetStoreDataResponse hasABTestDetails() {
        List<Map<String, Object>> abTestDetails = response.jsonPath().getList("ab_test_details");
        softAssertions.assertThat(abTestDetails)
                .describedAs("ab_test_details array")
                .isNotNull()
                .isNotEmpty();
        return this;
    }

    public VerifyGetStoreDataResponse hasResponseStructure() {
        Map<String, Object> responseBody = response.jsonPath().getMap("$");
        softAssertions.assertThat(responseBody)
                .describedAs("response body")
                .containsKeys("stores", "taxes", "available_delivery_options", "country_specification", "feature_flags",
                        "ab_test_details");
        return this;
    }

    public VerifyGetStoreDataResponse responseTimeIsLessThan(long milliseconds) {
        softAssertions.assertThat(response.getTime())
                .describedAs("response time")
                .isLessThan(milliseconds);
        return this;
    }

    @Step("Validate basic store details - Store ID, Name, and Code")
    public static void validateBasicStoreDetails(Response response, StoreTestData testData) {
        log.info("[ASSERTION GROUP] Validating basic store details for store code: {}", testData.getExpectedStoreCode());
        log.info("[EXECUTING] Assertions: statusCode=200, storesArrayNotNull, storeId, storeName, storeCode");
        
        assertThat(response)
                .statusCodeIs(200)
                .storesArrayIsNotNull()
                .findStoreByCode(testData.getExpectedStoreCode())
                .hasStoreId(testData.getExpectedStoreId())
                .hasStoreName(testData.getExpectedStoreName())
                .hasStoreCode(testData.getExpectedStoreCode())
                .assertAll();
        
        log.info("[PASSED] Basic store details validation completed successfully");
    }

    @Step("Validate location details - Latitude, Longitude, Landmark, and City")
    public static void validateLocationDetails(Response response, StoreTestData testData) {
        log.info("[ASSERTION GROUP] Validating location details for store: {}", testData.getExpectedStoreCode());
        log.info("[EXECUTING] Assertions: latitude, longitude, landmark, cityId");
        
        assertThat(response)
                .statusCodeIs(200)
                .findStoreByCode(testData.getExpectedStoreCode())
                .hasLatitude(testData.getExpectedLatitude())
                .hasLongitude(testData.getExpectedLongitude())
                .hasLandmark(testData.getExpectedLandmark())
                .hasCityId(testData.getExpectedCityId())
                .assertAll();
        
        log.info("[PASSED] Location details validation completed successfully");
    }

    @Step("Validate API response time is acceptable")
    public static void validateResponseTime(Response response) {
        long responseTime = response.getTime();
        log.info("[ASSERTION GROUP] Validating response time");
        log.info("[EXECUTING] Assertion: responseTime < 5000ms | Actual: {} ms", responseTime);
        
        assertThat(response)
                .statusCodeIs(200)
                .responseTimeIsLessThan(5000L)
                .assertAll();
        
        log.info("[PASSED] Response time validation completed successfully");
    }

    @Step("Validate response structure contains all required top-level fields")
    public static void validateResponseStructure(Response response) {
        log.info("[ASSERTION GROUP] Validating response structure");
        log.info("[EXECUTING] Assertion: hasResponseStructure (all required top-level fields present)");
        
        assertThat(response)
                .statusCodeIs(200)
                .hasResponseStructure()
                .assertAll();
        
        log.info("[PASSED] Response structure validation completed successfully");
    }

    @Step("Validate store status and service availability")
    public static void validateStoreStatus(Response response, StoreTestData testData) {
        log.info("[ASSERTION GROUP] Validating store status and service availability for store: {}", testData.getExpectedStoreCode());
        log.info("[EXECUTING] Assertions: storeStatus, pickupEnabled, takeawayEnabled, deliveryEnabled, dineInEnabled");
        
        assertThat(response)
                .statusCodeIs(200)
                .findStoreByCode(testData.getExpectedStoreCode())
                .hasStoreStatus(testData.getExpectedStoreStatus())
                .hasPickupEnabled()
                .hasTakeawayEnabled()
                .hasDeliveryEnabled()
                .hasDineInEnabled()
                .assertAll();
        
        log.info("[PASSED] Store status validation completed successfully");
    }

    @Step("Validate brand details are present")
    public static void validateBrandDetails(Response response, StoreTestData testData) {
        log.info("[ASSERTION GROUP] Validating brand details for store: {}", testData.getExpectedStoreCode());
        log.info("[EXECUTING] Assertion: hasBrandDetailsArray");
        
        assertThat(response)
                .statusCodeIs(200)
                .findStoreByCode(testData.getExpectedStoreCode())
                .hasBrandDetailsArray()
                .assertAll();
        
        log.info("[PASSED] Brand details validation completed successfully");
    }

    @Step("Validate taxes are returned in response")
    public static void validateTaxes(Response response) {
        log.info("[ASSERTION GROUP] Validating taxes in response");
        log.info("[EXECUTING] Assertion: hasTaxes");
        
        assertThat(response)
                .statusCodeIs(200)
                .hasTaxes()
                .assertAll();
        
        log.info("[PASSED] Taxes validation completed successfully");
    }

    @Step("Validate delivery options are available")
    public static void validateDeliveryOptions(Response response) {
        log.info("[ASSERTION GROUP] Validating delivery options in response");
        log.info("[EXECUTING] Assertion: hasDeliveryOptions");
        
        assertThat(response)
                .statusCodeIs(200)
                .hasDeliveryOptions()
                .assertAll();
        
        log.info("[PASSED] Delivery options validation completed successfully");
    }

    @Step("Validate country specification details")
    public static void validateCountrySpecification(Response response) {
        log.info("[ASSERTION GROUP] Validating country specification for India");
        log.info("[EXECUTING] Assertion: hasCountrySpecification(IND, ₹, INR, India, Asia/Kolkata)");
        
        assertThat(response)
                .statusCodeIs(200)
                .hasCountrySpecification("IND", "₹", "INR", "India", "Asia/Kolkata")
                .assertAll();
        
        log.info("[PASSED] Country specification validation completed successfully");
    }

    @Step("Validate feature flags are present")
    public static void validateFeatureFlags(Response response) {
        log.info("[ASSERTION GROUP] Validating feature flags in response");
        log.info("[EXECUTING] Assertion: hasFeatureFlags");
        
        assertThat(response)
                .statusCodeIs(200)
                .hasFeatureFlags()
                .assertAll();
        
        log.info("[PASSED] Feature flags validation completed successfully");
    }

    @Step("Validate store type and quick commerce eligibility")
    public static void validateStoreType(Response response, StoreTestData testData) {
        log.info("[ASSERTION GROUP] Validating store type and commerce eligibility for store: {}", testData.getExpectedStoreCode());
        log.info("[EXECUTING] Assertions: storeType, isNotQuickCommerceEligible, isNotQuickies");
        
        assertThat(response)
                .statusCodeIs(200)
                .findStoreByCode(testData.getExpectedStoreCode())
                .hasStoreType(testData.getExpectedStoreType())
                .isNotQuickCommerceEligible()
                .isNotQuickies()
                .assertAll();
        
        log.info("[PASSED] Store type validation completed successfully");
    }

    @Step("Validate business error response when stores are not found")
    public static void validateBusinessErrorForNoStores(Response response) {
        log.info("[ASSERTION GROUP] Validating business error response for no stores found");
        log.info("[EXECUTING] Assertions: statusCode=200, businessErrorCode=1101, message='We will open in your location soon!', storesArrayEmpty");
        
        assertThat(response)
                .statusCodeIs(200)
                .hasBusinessErrorCode(1101)
                .hasBusinessErrorMessage("We will open in your location soon!")
                .storesArrayIsEmpty()
                .assertAll();
        
        log.info("[PASSED] Business error validation completed successfully");
    }

}
