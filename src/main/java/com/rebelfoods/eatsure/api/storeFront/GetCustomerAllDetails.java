package com.rebelfoods.eatsure.api.storeFront;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;

public class GetCustomerAllDetails {

    private GetCustomerAllDetails() {
    }

    public static void getCustomerAllDetails(String appVersion, String deviceId, String clientOs) {
        given(SpecFactory.getForThanosWithAuth().build())
        .basePath(ApiConfigFactory.getConfig().v3()+ApiConfigFactory.getConfig().customer())
        .queryParam("app_version", appVersion)
                .queryParam("device_id", deviceId)
                .queryParam("client_os", clientOs)
                .queryParam("brand_id", "l34")
                .queryParam("platform", clientOs)
                .when().get(ApiConfigFactory.getConfig().getCustomerAllDetails())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();
                
        
    }

}
