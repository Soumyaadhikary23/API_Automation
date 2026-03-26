package com.rebelfoods.eatsure.pojo.testdata.mami;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductCustomizationTestData {

    @JsonProperty("testName")
    private String testName;

    @JsonProperty("testType")
    private String testType;

    @JsonProperty("productId")
    private String productId;

    @JsonProperty("storeId")
    private String storeId;

    @JsonProperty("brandId")
    private String brandId;

    @JsonProperty("appVersion")
    private String appVersion;

    @JsonProperty("deviceId")
    private String deviceId;

    @JsonProperty("clientOs")
    private String clientOs;

    @JsonProperty("expectedStatusCode")
    private Integer expectedStatusCode;

    @JsonProperty("expectedCustomisationsGroupsCount")
    private Integer expectedCustomisationsGroupsCount;

    @JsonProperty("expectedPersonalizedCustomizationCount")
    private Integer expectedPersonalizedCustomizationCount;

    @JsonProperty("expectedChildCustomizationGroupsCount")
    private Integer expectedChildCustomizationGroupsCount;

    @JsonProperty("expectedCustomizationGroupName")
    private String expectedCustomizationGroupName;

    @JsonProperty("expectedCustomizationMinSelection")
    private Integer expectedCustomizationMinSelection;

    @JsonProperty("expectedCustomizationMaxSelection")
    private Integer expectedCustomizationMaxSelection;

    @JsonProperty("expectedCustomizationName")
    private String expectedCustomizationName;

    @JsonProperty("expectedCustomizationPrice")
    private Double expectedCustomizationPrice;

    @JsonProperty("expectedCustomizationIsVeg")
    private Integer expectedCustomizationIsVeg;

    @JsonProperty("expectedErrorCode")
    private Integer expectedErrorCode;

    @JsonProperty("expectedErrorMessage")
    private String expectedErrorMessage;

    @JsonProperty("validateResponseBody")
    private Boolean validateResponseBody;
}
