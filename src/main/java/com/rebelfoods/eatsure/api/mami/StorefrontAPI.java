package com.rebelfoods.eatsure.api.mami;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;

import io.restassured.response.Response;

public class StorefrontAPI {

    private StorefrontAPI() {
    }

    public static Response get(String storeId, String brandId, String deviceId, String clientOs) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v4() + ApiConfigFactory.getConfig().mami())
        .queryParam("store_id", storeId)
        .queryParam("brand_id", brandId)
        .queryParam("anakin", ApiConfigFactory.getConfig().anakin())
        .queryParam("device_id", deviceId)
        .queryParam("client_os",clientOs)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().storefront())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }

    public static Response getWithoutStoreId(String brandId, String deviceId, String clientOs) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v4() + ApiConfigFactory.getConfig().mami())
        .queryParam("brand_id", brandId)
        .queryParam("anakin", ApiConfigFactory.getConfig().anakin())
        .queryParam("device_id", deviceId)
        .queryParam("client_os",clientOs)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().storefront())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }

    public static Response getWithoutBrandId(String storeId, String deviceId, String clientOs) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v4() + ApiConfigFactory.getConfig().mami())
        .queryParam("store_id", storeId)
        .queryParam("anakin", ApiConfigFactory.getConfig().anakin())
        .queryParam("device_id", deviceId)
        .queryParam("client_os",clientOs)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().storefront())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }

    public static Response getWithoutClientOs(String storeId, String brandId, String deviceId) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v4() + ApiConfigFactory.getConfig().mami())
        .queryParam("store_id", storeId)
        .queryParam("brand_id", brandId)
        .queryParam("anakin", ApiConfigFactory.getConfig().anakin())
        .queryParam("device_id", deviceId)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().storefront())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }

}
