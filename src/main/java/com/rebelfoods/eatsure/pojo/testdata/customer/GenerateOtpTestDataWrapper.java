package com.rebelfoods.eatsure.pojo.testdata.customer;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GenerateOtpTestDataWrapper {

    @JsonProperty("testData")
    private List<GenerateOtpTestData> testData;
}
