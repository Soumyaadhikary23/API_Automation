package com.rebelfoods.eatsure.api.mami;


import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public final class GetMasterConfigAPI {

    private GetMasterConfigAPI(){

    }
    public static Response get(String clientOs,String storeId,String anakin) {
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
                .basePath(ApiConfigFactory.getConfig().v3()+ApiConfigFactory.getConfig().mami())
                .queryParam("client_os", ClientOS)
                .queryParam("store_id", StoreId)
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

    public static Response getMasterConfigWithMissingParam(
            String clientOs,
            String storeId,
            String anakin,
            String missingParam) {

        var request = given(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3()+ApiConfigFactory.getConfig().mami())
                .log()
                .ifValidationFails();

        if (!"client_os".equals(missingParam) && clientOs != null) {
            request.queryParam("client_os", clientOs);
        }
        if (!"store_id".equals(missingParam) && storeId != null) {
            request.queryParam("store_id", storeId);
        }
        if (!"anakin".equals(missingParam) && anakin != null) {
            request.queryParam("anakin", anakin);
        }

        return request
                .when()
                .get(ApiConfigFactory.getConfig().getMasterConfig())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();
    }

}
