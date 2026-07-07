package com.rebelfoods.eatsure.pojo.testdata.storefront;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetV3loyaltyTestData {

    @JsonProperty("testName")
    private String testName;

    @JsonProperty("testType")
    private String testType;

    @JsonProperty("clientOs")
    private String clientOs;

    @JsonProperty("storeId")
    private String storeId;

    @JsonProperty("expectedStatusCode")
    private Integer expectedStatusCode;

}
