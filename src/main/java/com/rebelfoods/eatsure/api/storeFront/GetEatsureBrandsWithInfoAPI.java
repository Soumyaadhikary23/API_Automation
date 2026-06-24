package com.rebelfoods.eatsure.api.storefront;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;

import io.restassured.response.Response;

public class GetEatsureBrandsWithInfoAPI {

    private GetEatsureBrandsWithInfoAPI(){

    }

    public static Response get(String storeId, String deviceId, String clientOs) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v3())
        .queryParam("store_id", storeId)
        .queryParam("anakin", ApiConfigFactory.getConfig().anakin())
        .queryParam("device_id", deviceId)
        .queryParam("client_os", clientOs)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().getEatsureBrandsWithInfo())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }

     public static Response getWithoutAutoToken(String storeId, String deviceId, String clientOs) {

        return given()
        .spec(SpecFactory.getForThanos().build())
        .basePath(ApiConfigFactory.getConfig().v3())
        .queryParam("store_id", storeId)
        .queryParam("device_id", deviceId)
        .queryParam("client_os", clientOs)
        .log()
        .ifValidationFails()
        .when()
        .get(ApiConfigFactory.getConfig().getEatsureBrandsWithInfo())
        .then()
        .log()
        .ifError()
        .spec(SpecFactory.getResponseSpec().build())
        .extract()
        .response();
    }
}
