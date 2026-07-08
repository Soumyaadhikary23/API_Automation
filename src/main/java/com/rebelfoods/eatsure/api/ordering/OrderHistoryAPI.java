package com.rebelfoods.eatsure.api.ordering;

import com.rebelfoods.eatsure.auth.TokenManager;
import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class OrderHistoryAPI {

    private OrderHistoryAPI() {
        
    }

    public static Response get(String customerId, String appVersion, String deviceId, String clientOs, String brandId) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v4())
        .queryParam("customer_id", customerId)
        .queryParam("darthvader", TokenManager.getToken(clientOs))
        .queryParam("app_version", appVersion)
        .queryParam("device_id", deviceId)
        .queryParam("client_os", clientOs)
        .queryParam("brand_id", brandId)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().orderHistory())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }

    public static Response getWithoutClientOs(String customerId, String appVersion, String deviceId, String clientOs, String brandId) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v4())
        .queryParam("customer_id", customerId)
        .queryParam("darthvader", TokenManager.getToken(clientOs))
        .queryParam("app_version", appVersion)
        .queryParam("device_id", deviceId)
        .queryParam("brand_id", brandId)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().orderHistory())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }
}
