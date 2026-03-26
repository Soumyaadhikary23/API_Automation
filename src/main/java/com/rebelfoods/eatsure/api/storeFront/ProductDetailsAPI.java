package com.rebelfoods.eatsure.api.storefront;

import static io.restassured.RestAssured.given;

import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;

import io.restassured.response.Response;

public final class ProductDetailsAPI {

    private ProductDetailsAPI() {
    }

    public static Response get(String productId, String brandId, String storeId, boolean isMetadataRequired, String clientOs, String deviceId) {
        return given()
                .spec(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3() + ApiConfigFactory.getConfig().products())
                .queryParam("product_id", productId)
                .queryParam("brand_id", brandId)
                .queryParam("store_id", storeId)
                .queryParam("is_metadata_required", isMetadataRequired)
                .queryParam("anakin", ApiConfigFactory.getConfig().anakin())
                .queryParam("device_id", deviceId)
                .queryParam("client_os", clientOs)
                .log()
                .ifValidationFails()
                .when()
                .get(ApiConfigFactory.getConfig().getProductDetails())
                .then()
                .log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract()
                .response();
    }

}
