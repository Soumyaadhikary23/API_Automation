package com.rebelfoods.eatsure.api.mami;


import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public final class GetMasterConfigAPI {

    public GetMasterConfigAPI(){

    }
    public static Response getMasterConfigs(String clientOs,String storeId,String anakin) {
        return given(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3()+ApiConfigFactory.getConfig().mami())
                .queryParam("client_os", clientOs)
                .queryParam("store_id", storeId)
                .queryParam("anakin", anakin)
                .log()
                .ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getMasterConfig())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();

    }

    public static Response getMasterConfigDifferentData(
            String ClientOS,
            String StoreId,
            String anakin ) {

        return given(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3()
                        + ApiConfigFactory.getConfig().getMasterConfig())
                .log().all()
                .when()
                .get(ApiConfigFactory.getConfig().getMasterConfig())
                .then()
                .log().all()
                .extract()
                .response();
    }

}
