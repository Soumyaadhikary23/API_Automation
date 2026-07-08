package com.rebelfoods.eatsure.pojo.testdata.mami;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class StorefrontTestData {

    @JsonProperty("testName")
    private String testName;

    @JsonProperty("testType")
    private String testType;

    @JsonProperty("storeId")
    private String storeId;

    @JsonProperty("brandId")
    private String brandId;

    @JsonProperty("deviceId")
    private String deviceId;

    @JsonProperty("clientOs")
    private String clientOs;

    @JsonProperty("expectedStatusCode")
    private int expectedStatusCode;

    @JsonProperty("expectedCode")
    private int expectedCode;

    @JsonProperty("expectedMessage")
    private String expectedMessage;

    @JsonProperty("expectedPageSections")
    private List<String> expectedPageSections;
}
