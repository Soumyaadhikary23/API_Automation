package com.rebelfoods.eatsure.pojo.testdata.customer;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;


import lombok.Data;

public class GetCustomerAllDetialsTestWrapper {

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class GetCustomerAllDetialsTestDataWrapper {

        @JsonProperty("testData")
        private List<GetCustomerAllDetails> testData;
        
    }

}


