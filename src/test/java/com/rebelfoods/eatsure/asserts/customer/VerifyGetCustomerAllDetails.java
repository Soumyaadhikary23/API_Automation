package com.rebelfoods.eatsure.asserts.customer;

import com.rebelfoods.eatsure.asserts.VerifyResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class VerifyGetCustomerAllDetails extends VerifyResponse<VerifyGetCustomerAllDetails> {

    public VerifyGetCustomerAllDetails(Response response) {
        super(VerifyGetCustomerAllDetails.class, response);
    }

    public static VerifyGetCustomerAllDetails assertThat(Response response) {
        return new VerifyGetCustomerAllDetails(response);
    }

     @Step("Validate code is: {expectedCode}")
    public VerifyGetCustomerAllDetails validateCode(Integer expectedCode) {
        Integer actualCode = response.jsonPath().getInt("code");
        softAssertions.assertThat(actualCode)
                .describedAs("code")
                .isEqualTo(expectedCode);
        return selfType;
    }

}
