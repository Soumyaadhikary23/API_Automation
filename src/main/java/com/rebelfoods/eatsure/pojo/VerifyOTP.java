package com.rebelfoods.eatsure.pojo;

public class VerifyOTP {

    private String device_id;
    private String phone_number;
    private String otp;
    private String dialing_code;
    private String whatsapp_opt_in;
    private String brand_id;
    private String client_source;
    private String consent_source;
    private String send_plotline_events;

    public String getDevice_id() {
        return device_id;
    }

    public void setDevice_id(String device_id) {
        this.device_id = device_id;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public String getDialing_code() {
        return dialing_code;
    }

    public void setDialing_code(String dialing_code) {
        this.dialing_code = dialing_code;
    }

    public String getWhatsapp_opt_in() {
        return whatsapp_opt_in;
    }

    public void setWhatsapp_opt_in(String whatsapp_opt_in) {
        this.whatsapp_opt_in = whatsapp_opt_in;
    }

    public String getBrand_id() {
        return brand_id;
    }

    public void setBrand_id(String brand_id) {
        this.brand_id = brand_id;
    }

    public String getClient_source() {
        return client_source;
    }

    public void setClient_source(String client_source) {
        this.client_source = client_source;
    }

    public String getConsent_source() {
        return consent_source;
    }

    public void setConsent_source(String consent_source) {
        this.consent_source = consent_source;
    }

    public String getSend_plotline_events() {
        return send_plotline_events;
    }

    public void setSend_plotline_events(String send_plotline_events) {
        this.send_plotline_events = send_plotline_events;
    }

    public static class verifyOTPSerialization {
        VerifyOTP vo = new VerifyOTP();

    }
}
