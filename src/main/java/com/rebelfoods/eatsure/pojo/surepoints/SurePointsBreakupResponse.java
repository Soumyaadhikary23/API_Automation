package com.rebelfoods.eatsure.pojo.surepoints;

import java.util.List;

public class SurePointsBreakupResponse {

    private boolean is_auto_applied_coupon_removal;
    private List<Brand> brands;
    private List<Shipment> shipments;
    private ChargeDetails charge_details;
    private String client_os;
    private String country_code;
    private int brand_specific_credit_used;
    private int credit_balance;
    private String customer_id;
    private String darthvader;
    private boolean is_freebie_enabled;
    private int new_version;
    private String order_partner;
    private int store_id;

    public boolean isIs_auto_applied_coupon_removal() {
        return is_auto_applied_coupon_removal;
    }

    public void setIs_auto_applied_coupon_removal(boolean is_auto_applied_coupon_removal) {
        this.is_auto_applied_coupon_removal = is_auto_applied_coupon_removal;
    }

    public List<Brand> getBrands() {
        return brands;
    }

    public void setBrands(List<Brand> brands) {
        this.brands = brands;
    }

    public List<Shipment> getShipments() {
        return shipments;
    }

    public void setShipments(List<Shipment> shipments) {
        this.shipments = shipments;
    }

    public ChargeDetails getCharge_details() {
        return charge_details;
    }

    public void setCharge_details(ChargeDetails charge_details) {
        this.charge_details = charge_details;
    }

    public String getClient_os() {
        return client_os;
    }

    public void setClient_os(String client_os) {
        this.client_os = client_os;
    }

    public String getCountry_code() {
        return country_code;
    }

    public void setCountry_code(String country_code) {
        this.country_code = country_code;
    }

    public int getBrand_specific_credit_used() {
        return brand_specific_credit_used;
    }

    public void setBrand_specific_credit_used(int brand_specific_credit_used) {
        this.brand_specific_credit_used = brand_specific_credit_used;
    }

    public int getCredit_balance() {
        return credit_balance;
    }

    public void setCredit_balance(int credit_balance) {
        this.credit_balance = credit_balance;
    }

    public String getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(String customer_id) {
        this.customer_id = customer_id;
    }

    public String getDarthvader() {
        return darthvader;
    }

    public void setDarthvader(String darthvader) {
        this.darthvader = darthvader;
    }

    public boolean isIs_freebie_enabled() {
        return is_freebie_enabled;
    }

    public void setIs_freebie_enabled(boolean is_freebie_enabled) {
        this.is_freebie_enabled = is_freebie_enabled;
    }

    public int getNew_version() {
        return new_version;
    }

    public void setNew_version(int new_version) {
        this.new_version = new_version;
    }

    public String getOrder_partner() {
        return order_partner;
    }

    public void setOrder_partner(String order_partner) {
        this.order_partner = order_partner;
    }

    public int getStore_id() {
        return store_id;
    }

    public void setStore_id(int store_id) {
        this.store_id = store_id;
    }
}
