package com.rebelfoods.eatsure.api.storefront;

import com.rebelfoods.eatsure.auth.TokenManager;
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
                .queryParam("darthvader", TokenManager.getToken(clientOs))
                .queryParam("store_id", storeId)
                .queryParam("Brand-Id", brandId)
                .queryParam("total_amount", totalAmount)
                .queryParam("app_version", appVersion)
                .queryParam("device_id",deviceId)
                .queryParam("client_os",clientOs)
                .queryParam("long_range_enabled_virtual_stores", "")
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
                .queryParam("Brand-Id", brandId)
                .queryParam("total_amount", totalAmount)
                .queryParam("app_version", appVersion)
                .queryParam("device_id",deviceId)
                .queryParam("client_os",clientOs)
                .header("darthvader", TokenManager.getToken(clientOs))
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