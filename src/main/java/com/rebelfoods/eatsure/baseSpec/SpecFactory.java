package com.rebelfoods.eatsure.baseSpec;

import com.rebelfoods.eatsure.auth.AccessTokenContext;
import com.rebelfoods.eatsure.config.factory.ConfigFactory;
import com.rebelfoods.eatsure.config.factory.StagingConfigFactory;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class SpecFactory {

    private SpecFactory() {
    }

    public static ResponseSpecBuilder getResponseSpec() {
        ResponseSpecBuilder responseSpecBuilder = new ResponseSpecBuilder();
        if (ConfigFactory.getConfig().enableAPILogs()) {
            responseSpecBuilder.log(LogDetail.ALL);
        }
        return responseSpecBuilder;
    }

    private static RequestSpecBuilder get() {
        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder()
                .addHeader("Accept", "*/*")
                .addFilter(new AllureRestAssured());

        if (ConfigFactory.getConfig().enableAPILogs()) {
            requestSpecBuilder.log(LogDetail.ALL);
        }
        return requestSpecBuilder;
    }

    public static RequestSpecBuilder getForThanos() {
        return get()
                .setBaseUri(StagingConfigFactory.getConfig().thanosBaseUrl());
    }

    public static RequestSpecBuilder getForThanosWithAuth() {
        String token = AccessTokenContext.getAccessToken();
        if (token == null || token.isBlank()) {
            throw new IllegalStateException("Access token not initialized. Verify OTP bootstrap should run before authenticated APIs.");
        }

        return getForThanos()
                .addHeader("darthvader", token)
                .addQueryParam("darthvader", token);
    }

}
