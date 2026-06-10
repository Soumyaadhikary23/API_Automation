package com.rebelfoods.eatsure.api.storeFront;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.auth.GetDarthVaderToken;
import com.rebelfoods.eatsure.auth.TokenManager;
import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;

import io.restassured.response.Response;

public final class GetCustomerAllDetailsApi {

    private GetCustomerAllDetailsApi() {
    }

    public static Response getCustomerAllDetails(String appVersion, String deviceId, String clientOs) {
        return given(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3() + ApiConfigFactory.getConfig().customer())
                .queryParam("app_version", appVersion)
                .queryParam("device_id", deviceId)
                .queryParam("client_os", clientOs)
                .queryParam("brand_id", "134")
                .queryParam("platform", clientOs)
                .queryParam("darthvader", TokenManager.getToken(clientOs))
                .log()
                .ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getCustomerAllDetails())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();
    }

    public static Response getCustomerAllDetailsWithCustomToken(
            String appVersion,
            String deviceId,
            String clientOs,
            String token) {

        return given(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3()
                        + ApiConfigFactory.getConfig().customer())
                .queryParam("app_version", appVersion)
                .queryParam("device_id", deviceId)
                .queryParam("client_os", clientOs)
                .queryParam("brand_id", "134")
                .queryParam("platform", clientOs)
                .queryParam("darthvader", token)
                .log().all()
                .when()
                .get(ApiConfigFactory.getConfig().getCustomerAllDetails())
                .then()
                .log().all()
                .extract()
                .response();
    }

}
