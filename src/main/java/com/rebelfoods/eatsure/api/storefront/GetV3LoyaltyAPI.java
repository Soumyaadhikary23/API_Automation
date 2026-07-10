package com.rebelfoods.eatsure.api.storefront;

import com.rebelfoods.eatsure.baseSpec.SpecFactory;
import com.rebelfoods.eatsure.config.factory.ApiConfigFactory;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public final class GetV3LoyaltyAPI {

    private GetV3LoyaltyAPI() {
    }

    public static Response get(String Store_id, String ClientOs) {
        return given(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3() + ApiConfigFactory.getConfig().v3_loyalty())
                .queryParam("loyalty_card_data", true)
                .queryParam("mode", "online")
                .queryParam("loyalty_phase_four", 1)
                .queryParam("client_os", ClientOs)
                .queryParam("Store_id", Store_id)
                .log()
                .ifValidationFails()
                .when()
                .get()
                .then().log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract().
                response();
    }

    public static Response negativeResponse(
            boolean loyalty_card_data,
            String mode,
            String Store_id,
            Integer loyalty_phase_four,
            String ClientOs) {

        return given(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3_loyalty())
                .queryParam("loyalty_card_data", loyalty_card_data)
                .queryParam("mode", mode)
                .queryParam("loyalty_phase_four", loyalty_phase_four)
                .queryParam("client_os", ClientOs)
                .queryParam("Store_id", Store_id)
                .log()
                .ifValidationFails()
                .when()
                .get()
                .then().log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract().
                response();
    }

    public static Response withoutLoyaltyCardDataParam(
            String mode,
            String Store_id,
            Integer loyalty_phase_four,
            String ClientOs) {

        return given(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3_loyalty())
                .queryParam("mode", mode)
                .queryParam("loyalty_phase_four", loyalty_phase_four)
                .queryParam("client_os", ClientOs)
                .queryParam("Store_id", Store_id)
                .log()
                .ifValidationFails()
                .when()
                .get()
                .then().log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract().
                response();
    }

    public static Response withoutModeParam(
            boolean loyalty_card_data,
            String Store_id,
            Integer loyalty_phase_four,
            String ClientOs) {

        return given(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3_loyalty())
                .queryParam("loyalty_card_data", loyalty_card_data)
                .queryParam("loyalty_phase_four", loyalty_phase_four)
                .queryParam("client_os", ClientOs)
                .queryParam("Store_id", Store_id)
                .log()
                .ifValidationFails()
                .when()
                .get()
                .then().log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract().
                response();
    }

    public static Response withoutStoreIdParam(
            boolean loyalty_card_data,
            String mode,
            Integer loyalty_phase_four,
            String ClientOs) {

        return given(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3_loyalty())
                .queryParam("loyalty_card_data", loyalty_card_data)
                .queryParam("mode", mode)
                .queryParam("loyalty_phase_four", loyalty_phase_four)
                .queryParam("client_os", ClientOs)
                .log()
                .ifValidationFails()
                .when()
                .get()
                .then().log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract().
                response();
    }

    public static Response negativeParam(
            boolean loyalty_card_data,
            String mode,
            String Store_id,
            String ClientOs) {

        return given(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3_loyalty())
                .queryParam("loyalty_card_data", loyalty_card_data)
                .queryParam("mode", mode)
                .queryParam("client_os", ClientOs)
                .queryParam("Store_id", Store_id)
                .log()
                .ifValidationFails()
                .when()
                .get()
                .then().log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract().
                response();
    }

    public static Response withoutClientOsParam(
            boolean loyalty_card_data,
            String mode,
            String Store_id,
            Integer loyalty_phase_four) {

        return given(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3_loyalty())
                .queryParam("loyalty_card_data", loyalty_card_data)
                .queryParam("mode", mode)
                .queryParam("loyalty_phase_four", loyalty_phase_four)
                .queryParam("Store_id", Store_id)
                .log()
                .ifValidationFails()
                .when()
                .get()
                .then().log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract().
                response();
    }

    public static Response withoutLoyaltyPhaseFourParam(
            boolean loyalty_card_data,
            String mode,
            String Store_id,
            String ClientOs) {

        return given(SpecFactory.getForThanos().build())
                .basePath(ApiConfigFactory.getConfig().v3_loyalty())
                .queryParam("loyalty_card_data", loyalty_card_data)
                .queryParam("mode", mode)
                .queryParam("client_os", ClientOs)
                .queryParam("Store_id", Store_id)
                .log()
                .ifValidationFails()
                .when()
                .get()
                .then().log()
                .ifError()
                .spec(SpecFactory.getResponseSpec().build())
                .extract().
                response();

    }
}
