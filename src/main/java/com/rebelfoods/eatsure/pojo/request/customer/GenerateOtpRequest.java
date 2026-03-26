package com.rebelfoods.eatsure.pojo.request.customer;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GenerateOtpRequest {

    @JsonProperty("phone_number")
    private String phoneNumber;

    @JsonProperty("country_code")
    private String countryCode;

    @JsonProperty("dialing_code")
    private String dialingCode;

    @JsonProperty("is_new_customer")
    private Boolean isNewCustomer;

    @JsonProperty("communication_channel")
    private String communicationChannel;
}
