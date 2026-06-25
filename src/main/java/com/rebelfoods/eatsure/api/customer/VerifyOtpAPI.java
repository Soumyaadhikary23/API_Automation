package com.rebelfoods.eatsure.api.customer;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.auth.TokenManager;
import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;
import com.rebelfoods.eatsure.pojo.request.customer.VerifyOtpRequest;

import io.restassured.response.Response;
import io.restassured.http.ContentType;

public final class VerifyOtpAPI {

    private VerifyOtpAPI() {
    }

    public static Response verifyOtp(String appVersion, String deviceId, String clientOs,
                                     String clientSource, VerifyOtpRequest request) {
        Response response = given()
                .spec(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3() + ApiConfigFactory.getConfig().customer())
                .queryParam("anakin", ApiConfigFactory.getConfig().anakin())
                .queryParam("Client-Os", clientOs)
                .queryParam("device_id", deviceId)
                .queryParam("client_os", clientOs)
                .header("Client-Source", clientSource)
                .header("App-Version", appVersion)
                .header("Client-Os", clientOs)
                .header("device_id", deviceId)
                .header("Content-Type", "application/json")
                .contentType(ContentType.JSON)
                .body(request)
                .log()
                .ifValidationFails()
                .when()
                .post(ApiConfigFactory.getConfig().verifyOtp())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();

                String token = response.jsonPath().getString("data.customer.access_token");

                if (token != null) {
                    TokenManager.updateToken(clientOs, token);
                }

                return response;
    }
}
