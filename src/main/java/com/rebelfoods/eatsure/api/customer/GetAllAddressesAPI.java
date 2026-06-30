package com.rebelfoods.eatsure.api.customer;

import com.rebelfoods.eatsure.auth.TokenManager;
import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class GetAllAddressesAPI {

    private GetAllAddressesAPI() {
    }

     public static Response get(String brandId, String clientOs, String appVersion) {
        return given()
                .spec(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3() + ApiConfigFactory.getConfig().customer())
                .queryParam("brand_id", brandId)
                .queryParam("client_os", clientOs)
                .queryParam("app_version", appVersion)
                .queryParam("darthvader", TokenManager.getToken(clientOs))
                .log()
                .ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getAllAddresses())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();
    }

    public static Response getWithoutClientOs(String brandId, String clientOs, String appVersion) {
        return given()
                .spec(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3() + ApiConfigFactory.getConfig().customer())
                .queryParam("brand_id", brandId)
                .queryParam("app_version", appVersion)
                .queryParam("darthvader", TokenManager.getToken(clientOs))
                .log()
                .ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getAllAddresses())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();
    }
}
