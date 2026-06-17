package com.rebelfoods.eatsure.api.storefront;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;

import io.restassured.response.Response;

public final class ProductCustomizationAPI {

    private ProductCustomizationAPI() {
    }

    public static Response getProductCustomization(String productId, String storeId, String brandId, 
                                                  String appVersion, String deviceId, String clientOs) {
        return given()
                .spec(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3() + ApiConfigFactory.getConfig().products())
                .queryParam("product_id", productId)
                .queryParam("store_id", storeId)
                .queryParam("brand_id", brandId)
                .queryParam("anakin", ApiConfigFactory.getConfig().anakin())
                .queryParam("app_version", appVersion)
                .queryParam("device_id", deviceId)
                .queryParam("client_os", clientOs)
                .log()
                .ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getProductCustomization())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();
    }

}
