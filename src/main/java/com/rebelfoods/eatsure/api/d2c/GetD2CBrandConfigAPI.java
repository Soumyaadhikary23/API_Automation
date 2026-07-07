package com.rebelfoods.eatsure.api.d2c;

import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class GetD2CBrandConfigAPI {

    private GetD2CBrandConfigAPI() {
        
    }

    public static Response get(String name, String clientOs, String appVersion, String deviceId) {
        return given()
                .spec(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3())
                .queryParam("anakin", ApiConfigFactory.getConfig().anakin())
                .queryParam("name", name)
                .queryParam("client_os", clientOs)
                .queryParam("app_version", appVersion)
                .queryParam("deviceId", deviceId)
                .log()
                .ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getD2CBrandConfig())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();
    }

     public static Response getWithoutName(String clientOs, String appVersion, String deviceId) {
        return given()
                .spec(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3())
                .queryParam("anakin", ApiConfigFactory.getConfig().anakin())
                .queryParam("client_os", clientOs)
                .queryParam("app_version", appVersion)
                .queryParam("deviceId", deviceId)
                .log()
                .ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getD2CBrandConfig())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();
    }

    public static Response getWithoutClientOs(String name, String appVersion, String deviceId) {
        return given()
                .spec(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3())
                .queryParam("anakin", ApiConfigFactory.getConfig().anakin())
                .queryParam("name", name)
                .queryParam("app_version", appVersion)
                .queryParam("deviceId", deviceId)
                .log()
                .ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getD2CBrandConfig())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();
    }

}
