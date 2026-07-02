package com.rebelfoods.eatsure.api.storefront;

import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;

import static io.restassured.RestAssured.given;

import io.restassured.response.Response;

public class FreeProductsWithCategoriesAPI {

    private FreeProductsWithCategoriesAPI() {

    }

    public static Response get(String storeId, String brandId, Integer totalAmount, String deviceId, String clientOs, String appVersion) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v4() + ApiConfigFactory.getConfig().store())
        .queryParam("store_id", storeId)
        .queryParam("brand_id", brandId)
        .queryParam("total_amount", totalAmount)
        .queryParam("app_version", appVersion)
        .queryParam("device_id",deviceId)
        .queryParam("client_os",clientOs)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().freeProductsWithCategories())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }

    public static Response getWithoutStoreId(String brandId, Integer totalAmount, String deviceId, String clientOs, String appVersion) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v4() + ApiConfigFactory.getConfig().store())
        .queryParam("brand_id", brandId)
        .queryParam("total_amount", totalAmount)
        .queryParam("app_version", appVersion)
        .queryParam("device_id",deviceId)
        .queryParam("client_os",clientOs)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().freeProductsWithCategories())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }

}
