package com.rebelfoods.eatsure.pojo.testdata.storefront;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.rebelfoods.eatsure.pojo.testdata.mami.GetMasterConfigTestData;
import lombok.Data;

import java.util.List;

public class GetV3LoyaltyTestWrapper {


    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)

    public static class GetV3LoyaltyTestDataWrapper{
        @JsonProperty("testData")
        private List<GetV3loyaltyTestData> testData;
    }
}
