package com.rebelfoods.eatsure.pojo.testdata.mami;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetProductsTestData {

    @JsonProperty("testName")
    private String testName;

    @JsonProperty("testType")
    private String testType;

    @JsonProperty("storeId")
    private String storeId;

    @JsonProperty("brandId")
    private String brandId;

    @JsonProperty("clientOs")
    private String clientOs;

    @JsonProperty("deviceId")
    private String deviceId;

    @JsonProperty("subCategories")
    private Boolean subCategories;

    @JsonProperty("expectedStatusCode")
    private Integer expectedStatusCode;

    @JsonProperty("expectedCollectionName")
    private String expectedCollectionName;

    @JsonProperty("expectedBrandName")
    private String expectedBrandName;

    @JsonProperty("expectedStoreId")
    private Integer expectedStoreId;

    @JsonProperty("expectedBrandId")
    private Integer expectedBrandId;

    @JsonProperty("expectedSubCategories")
    private Boolean expectedSubCategories;

    @JsonProperty("expectedErrorCode")
    private Integer expectedErrorCode;

    @JsonProperty("expectedErrorMessage")
    private String expectedErrorMessage;

    @JsonProperty("validateResponseBody")
    private Boolean validateResponseBody;
}
