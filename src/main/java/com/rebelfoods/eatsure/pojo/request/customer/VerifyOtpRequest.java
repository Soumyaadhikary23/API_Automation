package com.rebelfoods.eatsure.pojo.request.customer;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class VerifyOtpRequest {

    @JsonProperty("device_id")
    private String deviceId;

    @JsonProperty("phone_number")
    private String phoneNumber;

    @JsonProperty("otp")
    private String otp;

    @JsonProperty("dialing_code")
    private String dialingCode;

    @JsonProperty("whatsapp_opt_in")
    private Integer whatsappOptIn;

    @JsonProperty("brand_id")
    private Integer brandId;

    @JsonProperty("client_source")
    private Integer clientSource;

    @JsonProperty("consent_source")
    private String consentSource;

    @JsonProperty("send_plotline_events")
    private String sendPlotlineEvents;
}
