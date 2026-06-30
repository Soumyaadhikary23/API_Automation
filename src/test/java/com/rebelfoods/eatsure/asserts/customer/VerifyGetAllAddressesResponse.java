package com.rebelfoods.eatsure.asserts.customer;

import io.restassured.response.Response;

import lombok.extern.slf4j.Slf4j;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

@Slf4j
public class VerifyGetAllAddressesResponse extends VerifyResponse<VerifyGetAllAddressesResponse> {

     public VerifyGetAllAddressesResponse(Response response) {
        super(VerifyGetAllAddressesResponse.class, response);
    }

    public static VerifyGetAllAddressesResponse assertThat(Response response) {
        return new VerifyGetAllAddressesResponse(response);
    }
}
