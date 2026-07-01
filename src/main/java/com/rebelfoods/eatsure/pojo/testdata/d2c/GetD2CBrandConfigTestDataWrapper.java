package com.rebelfoods.eatsure.pojo.testdata.d2c;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;


@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetD2CBrandConfigTestDataWrapper {

    @JsonProperty("testData")
    private List<GetD2CBrandConfigTestData> testData;
    
}
