package com.rebelfoods.eatsure.api.customer;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;
import com.rebelfoods.eatsure.pojo.request.customer.GenerateOtpRequest;

import io.restassured.response.Response;
import io.restassured.http.ContentType;

public final class GenerateOtpAPI {

    private GenerateOtpAPI() {
    }

    public static Response generateOtp(String appVersion, String deviceId, String clientOs, 
                                     GenerateOtpRequest request) {
        return given()
                .spec(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3() + ApiConfigFactory.getConfig().customer())
                .queryParam("app_version", appVersion)
                .queryParam("device_id", deviceId)
                .queryParam("client_os", clientOs)
                .header("Client-Os", clientOs)
                .header("device_id", deviceId)
                .header("Content-Type", "application/json")
                .contentType(ContentType.JSON)
                .body(request)
                .log()
                .ifValidationFails()
                .when()
                .post(ApiConfigFactory.getConfig().generateOtp())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();
    }

}
