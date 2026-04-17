package com.rebelfoods.eatsure.api.ordering;

import com.rebelfoods.eatsure.auth.TokenManager;
import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public final class ClearCartAPI {

    private ClearCartAPI() {
    }

    public static Response get(String customerId, String appVersion, String deviceId, String clientOs) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v3())
        .queryParam("customer_id", customerId)
        .queryParam("darthvader", TokenManager.getToken(clientOs))
        .queryParam("app_version", appVersion)
        .queryParam("device_id", deviceId)
        .queryParam("client_os", clientOs)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().getClearCart())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }

     public static Response getWithoutClientOs(String customerId, String appVersion, String deviceId, String clientOs) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v3())
        .queryParam("customer_id", customerId)
        .queryParam("darthvader", TokenManager.getToken(clientOs))
        .queryParam("app_version", appVersion)
        .queryParam("device_id", deviceId)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().getClearCart())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }

     public static Response getWithoutAuthToken(String customerId, String appVersion, String deviceId, String clientOs) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v3())
        .queryParam("customer_id", customerId)
        .queryParam("app_version", appVersion)
        .queryParam("device_id", deviceId)
        .queryParam("client_os", clientOs)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().getClearCart())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }
}
