package com.rebelfoods.eatsure.api.cart;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;
import com.rebelfoods.eatsure.auth.GetDarthVaderToken;

import io.restassured.response.Response;

public final class GetCancellationPolicyAPI {

    private GetCancellationPolicyAPI() {
    }

    public static Response get(String storeId, String storeCode, String countryCode, String deviceId, String clientOs) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v1())
        .queryParam("store_id", storeId)
        .queryParam("store_code", storeCode)
        .queryParam("country_code", countryCode)
        .queryParam("darthvader", GetDarthVaderToken.getToken(clientOs))
        .queryParam("device_id",deviceId)
        .queryParam("client_os",clientOs)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().getCancellationPolicy())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }

     public static Response getWithoutAuthToken(String storeId, String storeCode, String countryCode, String deviceId, String clientOs) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v1())
        .queryParam("store_id", storeId)
        .queryParam("store_code", storeCode)
        .queryParam("country_code", countryCode)
        .queryParam("device_id",deviceId)
        .queryParam("client_os",clientOs)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().getCancellationPolicy())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }
}
