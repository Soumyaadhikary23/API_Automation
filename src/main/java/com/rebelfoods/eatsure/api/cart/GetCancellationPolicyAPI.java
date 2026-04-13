package com.rebelfoods.eatsure.api.cart;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;

import io.restassured.response.Response;

public final class GetCancellationPolicyAPI {

    private GetCancellationPolicyAPI() {
    }

    public static Response get(String storeId, String storeCode, String customerId, String countryCode, String darthVader, String deviceId, String clientOs) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v1())
        .queryParam("store_id", storeId)
        .queryParam("customer_id", customerId)
        .queryParam("store_code", storeCode)
        .queryParam("country_code", countryCode)
        .queryParam("darthvader", darthVader)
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
