package com.rebelfoods.eatsure.pojo.testdata.mami;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductDetailsTestData {

    @JsonProperty("testName")
    private String testName;

    @JsonProperty("testType")
    private String testType;

    @JsonProperty("productId")
    private String productId;

    @JsonProperty("brandId")
    private String brandId;

    @JsonProperty("storeId")
    private String storeId;

    @JsonProperty("isMetadataRequired")
    private Boolean isMetadataRequired;

    @JsonProperty("clientOs")
    private String clientOs;

    @JsonProperty("deviceId")
    private String deviceId;

    @JsonProperty("expectedStatusCode")
    private Integer expectedStatusCode;

    @JsonProperty("expectedProductId")
    private Integer expectedProductId;

    @JsonProperty("expectedProductName")
    private String expectedProductName;

    @JsonProperty("expectedBrandId")
    private Integer expectedBrandId;

    @JsonProperty("expectedBrandName")
    private String expectedBrandName;

    @JsonProperty("expectedStoreId")
    private Integer expectedStoreId;

    @JsonProperty("expectedIsVeg")
    private Integer expectedIsVeg;

    @JsonProperty("expectedIsAvailable")
    private Integer expectedIsAvailable;

    @JsonProperty("expectedIsActive")
    private Integer expectedIsActive;

    @JsonProperty("expectedPrice")
    private Integer expectedPrice;

    @JsonProperty("expectedRating")
    private Double expectedRating;

    @JsonProperty("expectedErrorCode")
    private Integer expectedErrorCode;

    @JsonProperty("expectedErrorMessage")
    private String expectedErrorMessage;

    @JsonProperty("validateResponseBody")
    private Boolean validateResponseBody;

}
