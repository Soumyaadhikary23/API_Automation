package com.rebelfoods.eatsure.asserts.storeFront;

import java.util.List;
import java.util.Map;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.restassured.response.Response;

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

}
