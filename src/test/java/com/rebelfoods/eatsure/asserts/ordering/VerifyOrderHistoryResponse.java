package com.rebelfoods.eatsure.asserts.ordering;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class VerifyOrderHistoryResponse extends VerifyResponse<VerifyOrderHistoryResponse> {

   public VerifyOrderHistoryResponse(Response response) {
        super(VerifyOrderHistoryResponse.class, response);
    }

    public static VerifyOrderHistoryResponse assertThat(Response response) {
        return new VerifyOrderHistoryResponse(response);
    }

}
