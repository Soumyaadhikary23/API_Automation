package com.rebelfoods.eatsure.api.storefront;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;
import com.rebelfoods.eatsure.constants.FrameworkConstants.CLIENT_OS;

import io.restassured.response.Response;

public final class GetStoreDataAPI {
    
    private GetStoreDataAPI() {
    }

    public static Response get(CLIENT_OS clientOS, String latitude, String longitude) {
        return given()
                .spec(SpecFactory.getForThanos(clientOS).build())
                .basePath(ApiConfigFactory.getConfig().v4())
                .queryParam("latitude", latitude)
                .queryParam("longitude", longitude)
                .queryParam("anakin", ApiConfigFactory.getConfig().anakin())
                .log()
                .ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getStoreData())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();
    }

}
