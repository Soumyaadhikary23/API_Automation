package com.rebelfoods.eatsure.asserts.storefront;

import java.util.List;
import java.util.Map;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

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

    @Step("Validate stores array is not null")
    public VerifyGetStoreDataResponse storesArrayIsNotNull() {
        softAssertions.assertThat(response.jsonPath().getList("stores"))
                .describedAs("stores array")
                .isNotNull();
        return this;
    }

    @Step("Validate business error code: {expectedErrorCode}")
    public VerifyGetStoreDataResponse hasBusinessErrorCode(Integer expectedErrorCode) {
        softAssertions.assertThat(response.jsonPath().getInt("business_error_code"))
                .describedAs("business_error_code")
                .isEqualTo(expectedErrorCode);
        return this;
    }

    @Step("Validate business error message: {expectedErrorMessage}")
    public VerifyGetStoreDataResponse hasBusinessErrorMessage(String expectedErrorMessage) {
        softAssertions.assertThat(response.jsonPath().getString("message"))
                .describedAs("business error message")
                .isEqualTo(expectedErrorMessage);
        return this;
    }

    @Step("Validate stores array is empty")
    public VerifyGetStoreDataResponse storesArrayIsEmpty() {
        List<Object> stores = response.jsonPath().getList("stores");
        softAssertions.assertThat(stores)
                .describedAs("stores array")
                .isNotNull()
                .isEmpty();
        return this;
    }

    @Step("Find store by code: {storeCode}")
    public VerifyGetStoreDataResponse findStoreByCode(String storeCode) {
        List<Map<String, Object>> stores = response.jsonPath().getList("stores");
        softAssertions.assertThat(stores)
                .describedAs("stores array")
                .isNotNull()
                .isNotEmpty();

        this.currentStore = stores.stream()
                .filter(store -> storeCode.equals(store.get("store_code")))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Store with code: " + storeCode + " not found"));

        softAssertions.assertThat(currentStore)
                .describedAs("Store with code: " + storeCode)
                .isNotNull();
        return this;
    }

    @Step("Validate store ID: {expectedStoreId}")
    public VerifyGetStoreDataResponse hasStoreId(Integer expectedStoreId) {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        softAssertions.assertThat(currentStore.get("store_id"))
                .describedAs("store_id")
                .isEqualTo(expectedStoreId);
        return this;
    }

    @Step("Validate store name: {expectedStoreName}")
    public VerifyGetStoreDataResponse hasStoreName(String expectedStoreName) {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        softAssertions.assertThat(currentStore.get("name"))
                .describedAs("store name")
                .isEqualTo(expectedStoreName);
        return this;
    }

    @Step("Validate store code: {expectedStoreCode}")
    public VerifyGetStoreDataResponse hasStoreCode(String expectedStoreCode) {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        softAssertions.assertThat(currentStore.get("store_code"))
                .describedAs("store_code")
                .isEqualTo(expectedStoreCode);
        return this;
    }

    @Step("Validate city name: {expectedCityName}")
    public VerifyGetStoreDataResponse hasCityName(String expectedCityName) {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        Map<String, Object> location = (Map<String, Object>) currentStore.get("location");
        softAssertions.assertThat(location)
                .describedAs("location object")
                .isNotNull();
        softAssertions.assertThat(location.get("city_name"))
                .describedAs("city_name")
                .isEqualTo(expectedCityName);
        return this;
    }

    @Step("Validate city ID: {expectedCityId}")
    public VerifyGetStoreDataResponse hasCityId(Integer expectedCityId) {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        Map<String, Object> location = (Map<String, Object>) currentStore.get("location");
        softAssertions.assertThat(location)
                .describedAs("location object")
                .isNotNull();
        softAssertions.assertThat(location.get("city_id"))
                .describedAs("city_id")
                .isEqualTo(expectedCityId);
        return this;
    }

    @Step("Validate latitude: {expectedLatitude}")
    public VerifyGetStoreDataResponse hasLatitude(Double expectedLatitude) {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        Map<String, Object> location = (Map<String, Object>) currentStore.get("location");
        softAssertions.assertThat(location)
                .describedAs("location object")
                .isNotNull();
        Object lat = location.get("latitude");
        softAssertions.assertThat(lat)
                .describedAs("latitude")
                .isEqualTo(expectedLatitude.floatValue());
        return this;
    }

    @Step("Validate longitude: {expectedLongitude}")
    public VerifyGetStoreDataResponse hasLongitude(Double expectedLongitude) {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        Map<String, Object> location = (Map<String, Object>) currentStore.get("location");
        softAssertions.assertThat(location)
                .describedAs("location object")
                .isNotNull();
        Object lng = location.get("longitude");
        softAssertions.assertThat(lng)
                .describedAs("longitude")
                .isEqualTo(expectedLongitude.floatValue());
        return this;
    }

    @Step("Validate landmark: {expectedLandmark}")
    public VerifyGetStoreDataResponse hasLandmark(String expectedLandmark) {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        Map<String, Object> location = (Map<String, Object>) currentStore.get("location");
        softAssertions.assertThat(location)
                .describedAs("location object")
                .isNotNull();
        softAssertions.assertThat(location.get("landmark"))
                .describedAs("landmark")
                .isEqualTo(expectedLandmark);
        return this;
    }

    @Step("Validate store type: {expectedStoreType}")
    public VerifyGetStoreDataResponse hasStoreType(String expectedStoreType) {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        softAssertions.assertThat(currentStore.get("store_type"))
                .describedAs("store_type")
                .isEqualTo(expectedStoreType);
        return this;
    }

    @Step("Validate is rebel plus: {expectedIsRebelPlus}")
    public VerifyGetStoreDataResponse hasIsRebelPlus(Integer expectedIsRebelPlus) {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        softAssertions.assertThat(currentStore.get("is_rebel_plus"))
                .describedAs("is_rebel_plus")
                .isEqualTo(expectedIsRebelPlus);
        return this;
    }

    @Step("Validate store status: {expectedStoreStatus}")
    public VerifyGetStoreDataResponse hasStoreStatus(String expectedStoreStatus) {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        Map<String, Object> storeStatus = (Map<String, Object>) currentStore.get("store_status");
        softAssertions.assertThat(storeStatus)
                .describedAs("store_status object")
                .isNotNull();
        softAssertions.assertThat(storeStatus.get("status"))
                .describedAs("store_status.status")
                .isEqualTo(expectedStoreStatus);
        return this;
    }

    @Step("Validate is opened: {expectedIsOpened}")
    public VerifyGetStoreDataResponse hasIsOpened(Integer expectedIsOpened) {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        Map<String, Object> storeStatus = (Map<String, Object>) currentStore.get("store_status");
        softAssertions.assertThat(storeStatus)
                .describedAs("store_status object")
                .isNotNull();
        softAssertions.assertThat(storeStatus.get("is_opened"))
                .describedAs("store_status.is_opened")
                .isEqualTo(expectedIsOpened);
        return this;
    }

    @Step("Validate pickup is enabled")
    public VerifyGetStoreDataResponse hasPickupEnabled() {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        Map<String, Object> storeStatus = (Map<String, Object>) currentStore.get("store_status");
        softAssertions.assertThat(storeStatus)
                .describedAs("store_status object")
                .isNotNull();
        softAssertions.assertThat(storeStatus.get("pickup"))
                .describedAs("store_status.pickup")
                .isEqualTo(1);
        return this;
    }

    @Step("Validate takeaway is enabled")
    public VerifyGetStoreDataResponse hasTakeawayEnabled() {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        Map<String, Object> storeStatus = (Map<String, Object>) currentStore.get("store_status");
        softAssertions.assertThat(storeStatus)
                .describedAs("store_status object")
                .isNotNull();
        softAssertions.assertThat(storeStatus.get("takeaway"))
                .describedAs("store_status.takeaway")
                .isEqualTo(1);
        return this;
    }

    @Step("Validate delivery is enabled")
    public VerifyGetStoreDataResponse hasDeliveryEnabled() {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        Map<String, Object> storeStatus = (Map<String, Object>) currentStore.get("store_status");
        softAssertions.assertThat(storeStatus)
                .describedAs("store_status object")
                .isNotNull();
        softAssertions.assertThat(storeStatus.get("delivery"))
                .describedAs("store_status.delivery")
                .isEqualTo(1);
        return this;
    }

    @Step("Validate dine-in is enabled")
    public VerifyGetStoreDataResponse hasDineInEnabled() {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        Map<String, Object> storeStatus = (Map<String, Object>) currentStore.get("store_status");
        softAssertions.assertThat(storeStatus)
                .describedAs("store_status object")
                .isNotNull();
        softAssertions.assertThat(storeStatus.get("dine_in"))
                .describedAs("store_status.dine_in")
                .isEqualTo(1);
        return this;
    }

    @Step("Validate brand details array is present")
    public VerifyGetStoreDataResponse hasBrandDetailsArray() {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        List<Map<String, Object>> brandDetails = (List<Map<String, Object>>) currentStore.get("brand_details");
        softAssertions.assertThat(brandDetails)
                .describedAs("brand_details")
                .isNotNull();
        return this;
    }

    @Step("Validate not quick commerce eligible")
    public VerifyGetStoreDataResponse isNotQuickCommerceEligible() {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        softAssertions.assertThat(currentStore.get("is_quick_commerce_eligible"))
                .describedAs("is_quick_commerce_eligible")
                .isEqualTo(false);
        return this;
    }

    @Step("Validate not quickies")
    public VerifyGetStoreDataResponse isNotQuickies() {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        softAssertions.assertThat(currentStore.get("is_quickies"))
                .describedAs("is_quickies")
                .isEqualTo(false);
        return this;
    }

    @Step("Validate taxes are present")
    public VerifyGetStoreDataResponse hasTaxes() {
        List<Map<String, Object>> taxes = response.jsonPath().getList("taxes");
        softAssertions.assertThat(taxes)
                .describedAs("taxes array")
                .isNotNull()
                .isNotEmpty();
        softAssertions.assertThat(taxes.get(0))
                .describedAs("taxes[0]")
                .containsKeys("value", "tax_category", "name", "code");
        return this;
    }

    @Step("Validate delivery options are available")
    public VerifyGetStoreDataResponse hasDeliveryOptions() {
        Map<String, Object> deliveryOptions = response.jsonPath().getMap("available_delivery_options");
        softAssertions.assertThat(deliveryOptions)
                .describedAs("available_delivery_options")
                .isNotNull()
                .containsKeys("deliver_now", "deliver_later", "takeaway", "dine_in", "quick_commerce");
        return this;
    }

    @Step("Validate country specification: {isoCode}, {currencySymbol}, {currencyCode}, {countryName}, {timeZone}")
    public VerifyGetStoreDataResponse hasCountrySpecification(String isoCode, String currencySymbol,
            String currencyCode, String countryName, String timeZone) {
        Map<String, Object> countrySpec = response.jsonPath().getMap("country_specification");
        softAssertions.assertThat(countrySpec)
                .describedAs("country_specification")
                .isNotNull();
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
        return this;
    }

    @Step("Validate feature flags are present")
    public VerifyGetStoreDataResponse hasFeatureFlags() {
        Map<String, Object> featureFlags = response.jsonPath().getMap("feature_flags");
        softAssertions.assertThat(featureFlags)
                .describedAs("feature_flags")
                .isNotNull();
        return this;
    }

    @Step("Validate AB test details are present")
    public VerifyGetStoreDataResponse hasABTestDetails() {
        List<Map<String, Object>> abTestDetails = response.jsonPath().getList("ab_test_details");
        softAssertions.assertThat(abTestDetails)
                .describedAs("ab_test_details array")
                .isNotNull()
                .isNotEmpty();
        return this;
    }

    @Step("Validate response structure")
    public VerifyGetStoreDataResponse hasResponseStructure() {
        Map<String, Object> responseBody = response.jsonPath().getMap("$");
        softAssertions.assertThat(responseBody)
                .describedAs("response body")
                .containsKeys("stores", "taxes", "available_delivery_options", "country_specification", "feature_flags",
                        "ab_test_details");
        return this;
    }

    @Step("Validate response time is less than {milliseconds}ms")
    public VerifyGetStoreDataResponse responseTimeIsLessThan(long milliseconds) {
        softAssertions.assertThat(response.getTime())
                .describedAs("response time")
                .isLessThan(milliseconds);
        return this;
    }

    @Step("Validate store_status.is_opened is {expectedIsOpened} and status is '{expectedStatus}'")
    public VerifyGetStoreDataResponse hasStoreStatusOpenedAndStatus(Integer expectedIsOpened, String expectedStatus) {
        softAssertions.assertThat(currentStore)
                .describedAs("currentStore must not be null")
                .isNotNull();
        Map<String, Object> storeStatus = (Map<String, Object>) currentStore.get("store_status");
        softAssertions.assertThat(storeStatus)
                .describedAs("store_status object")
                .isNotNull();
        softAssertions.assertThat(storeStatus.get("is_opened"))
                .describedAs("store_status.is_opened")
                .isEqualTo(expectedIsOpened);
        softAssertions.assertThat(storeStatus.get("status"))
                .describedAs("store_status.status")
                .isEqualTo(expectedStatus);
        return this;
    }

    @Step("Validate available_delivery_options has deliver_now as active and default")
    public VerifyGetStoreDataResponse hasDeliverNowAsActiveAndDefault() {
        Map<String, Object> deliveryOptions = response.jsonPath().getMap("available_delivery_options");
        softAssertions.assertThat(deliveryOptions)
                .describedAs("available_delivery_options")
                .isNotNull();
        
        Map<String, Object> deliverNow = (Map<String, Object>) deliveryOptions.get("deliver_now");
        softAssertions.assertThat(deliverNow)
                .describedAs("deliver_now object")
                .isNotNull();
        
        softAssertions.assertThat(deliverNow.get("status"))
                .describedAs("deliver_now.status")
                .isEqualTo("active");
        softAssertions.assertThat(deliverNow.get("is_default"))
                .describedAs("deliver_now.is_default")
                .isEqualTo(true);
        return this;
    }

    @Step("Validate only deliver_now has is_default as true in available_delivery_options")
    public VerifyGetStoreDataResponse hasOnlyDeliverNowAsDefault() {
        Map<String, Object> deliveryOptions = response.jsonPath().getMap("available_delivery_options");
        softAssertions.assertThat(deliveryOptions)
                .describedAs("available_delivery_options")
                .isNotNull();
        
        int defaultCount = 0;
        String defaultOption = null;
        
        for (Map.Entry<String, Object> entry : deliveryOptions.entrySet()) {
            String optionName = entry.getKey();
            Map<String, Object> option = (Map<String, Object>) entry.getValue();
            
            if (option != null && option.get("is_default") != null) {
                Boolean isDefault = (Boolean) option.get("is_default");
                if (Boolean.TRUE.equals(isDefault)) {
                    defaultCount++;
                    defaultOption = optionName;
                }
            }
        }
        
        softAssertions.assertThat(defaultCount)
                .describedAs("Number of delivery options with is_default=true")
                .isEqualTo(1);
        
        softAssertions.assertThat(defaultOption)
                .describedAs("Delivery option with is_default=true")
                .isEqualTo("deliver_now");
        return this;
    }

}
