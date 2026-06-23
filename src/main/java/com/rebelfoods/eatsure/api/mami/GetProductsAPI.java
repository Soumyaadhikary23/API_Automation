package com.rebelfoods.eatsure.api.mami;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;

import io.restassured.response.Response;

public final class GetProductsAPI {

    private GetProductsAPI() {
    }

    public static Response get(String storeId, String brandId, String clientOs, String deviceId, boolean subCategories) {
        Response response = given()
                .spec(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3() + ApiConfigFactory.getConfig().mami())
                .queryParam("store_id", storeId)
                .queryParam("brand_id", brandId)
                .queryParam("anakin", ApiConfigFactory.getConfig().anakin())
                .queryParam("sub_categories", subCategories)
                .queryParam("device_id", deviceId)
                .queryParam("client_os", clientOs)
                .log()
                .ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getProducts())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return response;
    }

}
