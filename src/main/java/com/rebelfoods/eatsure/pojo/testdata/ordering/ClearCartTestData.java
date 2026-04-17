package com.rebelfoods.eatsure.pojo.testdata.ordering;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClearCartTestData {

    @JsonProperty("testName")
    private String testName;

    @JsonProperty("testType")
    private String testType;

    @JsonProperty("customerId")
    private String customerId;

    @JsonProperty("appVersion")
    private String appVersion;

    @JsonProperty("deviceId")
    private String deviceId;

    @JsonProperty("clientOs")
    private String clientOs;

    @JsonProperty("expectedStatusCode")
    private Integer expectedStatusCode;

    @JsonProperty("expectedCustomerId")
    private Long expectedCustomerId;

    @JsonProperty("expectedAuthenticatedCustomerId")
    private Long expectedAuthenticatedCustomerId;

    @JsonProperty("expectedMessage")
    private String expectedMessage;

    @JsonProperty("expectedErrorCode")
    private Integer expectedErrorCode;

}
