package com.rebelfoods.eatsure.pojo;

public class GenerateOTP {

    private String phone_number;
    private String country_code;
    private String dialing_code;
    private boolean is_new_customer;
    private String communication_channel;

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getCountry_code() {
        return country_code;
    }

    public void setCountry_code(String country_code) {
        this.country_code = country_code;
    }

    public String getDialing_code() {
        return dialing_code;
    }

    public void setDialing_code(String dialing_code) {
        this.dialing_code = dialing_code;
    }

    public boolean isIs_new_customer() {
        return is_new_customer;
    }

    public void setIs_new_customer(boolean is_new_customer) {
        this.is_new_customer = is_new_customer;
    }

    public String getCommunication_channel() {
        return communication_channel;
    }

    public void setCommunication_channel(String communication_channel) {
        this.communication_channel = communication_channel;
    }


    public static class GenarateOTPSerialization {
        GenerateOTP go = new GenerateOTP();

    }
}
