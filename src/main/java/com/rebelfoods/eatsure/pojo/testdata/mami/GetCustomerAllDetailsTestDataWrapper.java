package com.rebelfoods.eatsure.pojo.testdata.mami;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class GetCustomerAllDetailsTestDataWrapper {

    @JsonProperty("testData")
    private List<GetCustomerAllDetails> testData;
}
