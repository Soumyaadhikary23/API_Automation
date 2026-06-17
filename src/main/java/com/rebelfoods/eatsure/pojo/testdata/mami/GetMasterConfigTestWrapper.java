package com.rebelfoods.eatsure.pojo.testdata.mami;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

import java.util.List;

public class GetMasterConfigTestWrapper {

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class GetMasterConfigTestDataWrapper {

        @JsonProperty("testData")
        private List<GetMasterConfigTestData> testData;

    }
}
