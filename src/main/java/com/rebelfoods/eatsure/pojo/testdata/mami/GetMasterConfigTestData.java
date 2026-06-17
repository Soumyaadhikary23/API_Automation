package com.rebelfoods.eatsure.pojo.testdata.mami;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetMasterConfigTestData {
    @JsonProperty("testName")
    private String testName;

    @JsonProperty("testType")
    private String testType;

    @JsonProperty("storeId")
    private String storeId;

    @JsonProperty("anakin")
    private String anakin;

    @JsonProperty("clientOs")
    private String clientOs;

    @JsonProperty("expectedStatusCode")
    private Integer expectedStatusCode;


}
