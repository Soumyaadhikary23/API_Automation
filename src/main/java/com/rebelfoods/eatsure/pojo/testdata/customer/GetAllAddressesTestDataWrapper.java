package com.rebelfoods.eatsure.pojo.testdata.customer;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetAllAddressesTestDataWrapper {

     @JsonProperty("testData")
    private List<GetAllAddressesTestData> testData;
}
