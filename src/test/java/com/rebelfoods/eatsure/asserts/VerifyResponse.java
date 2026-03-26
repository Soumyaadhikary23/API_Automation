
package com.rebelfoods.eatsure.asserts;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import org.assertj.core.api.Assertions;
import org.assertj.core.api.SoftAssertions;

import com.rebelfoods.eatsure.asserts.mami.VerifyGetProductsResponse;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public abstract class VerifyResponse<SELF_TYPE extends VerifyResponse<?>> {
    protected SELF_TYPE selfType;
    protected Response response;
    protected SoftAssertions softAssertions;

    protected VerifyResponse(Class<SELF_TYPE> selfType, Response response) {
        this.selfType = selfType.cast(this);
        this.response = response;
        this.softAssertions = new SoftAssertions();
    }

    public SELF_TYPE statusCodeIs(int statusCode) {
        Assertions.assertThat(response.getStatusCode()).describedAs("statusCode")
                .isEqualTo(statusCode);
        return selfType;
    }

    public SELF_TYPE containsValue(String value) {
        softAssertions
                .assertThat(response.getBody().asString())
                .describedAs("responseBody")
                .contains(value);
        return selfType;
    }

    public SELF_TYPE matchesSchema(String fileClassPath) {
        softAssertions
                .assertThat(response.then().body(matchesJsonSchemaInClasspath(fileClassPath)))
                .describedAs("Schema validation")
                .getWritableAssertionInfo();
        return selfType;
    }

    public SELF_TYPE codeIs(int expectedCode) {
        int actualCode = response.path("code");
        softAssertions.assertThat(actualCode)
                .isEqualTo(expectedCode);
        return selfType;
    }

    @Step("Validate response time is less than {expectedTime} ms")
    public SELF_TYPE responseTimeIsLessThan(long expectedTime) {
        softAssertions.assertThat(response.getTime())
                .describedAs("response_time")
                .isLessThan(expectedTime);
        return selfType;
    }

    public void assertAll() {
        softAssertions.assertAll();
    }

}