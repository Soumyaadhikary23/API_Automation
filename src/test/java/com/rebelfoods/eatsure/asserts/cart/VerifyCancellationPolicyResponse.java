package com.rebelfoods.eatsure.asserts.cart;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.restassured.response.Response;

public class VerifyCancellationPolicyResponse extends VerifyResponse<VerifyCancellationPolicyResponse> {

    public VerifyCancellationPolicyResponse(Response response) {
        super(VerifyCancellationPolicyResponse.class, response);
    }

    public static VerifyCancellationPolicyResponse assertThat(Response response) {
        return new VerifyCancellationPolicyResponse(response);
    }

}
