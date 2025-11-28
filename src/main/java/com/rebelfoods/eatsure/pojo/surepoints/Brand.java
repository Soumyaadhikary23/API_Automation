package com.rebelfoods.eatsure.pojo.surepoints;

import java.util.List;

public class Brand {

    private int brand_id;
    private int client_source_id;
    private int is_future_order;
    private String name;
    private List<Product> product;
    private List<Object> combo;
    private int sp_applied;
    private double sp_applied_in_currency;
    private int store_id;
    private int is_sure_points_applicable;
    private long timestamp;

    public int getBrand_id() {
        return brand_id;
    }

    public void setBrand_id(int brand_id) {
        this.brand_id = brand_id;
    }

    public int getClient_source_id() {
        return client_source_id;
    }

    public void setClient_source_id(int client_source_id) {
        this.client_source_id = client_source_id;
    }

    public int getIs_future_order() {
        return is_future_order;
    }

    public void setIs_future_order(int is_future_order) {
        this.is_future_order = is_future_order;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Product> getProduct() {
        return product;
    }

    public void setProduct(List<Product> product) {
        this.product = product;
    }

    public List<Object> getCombo() {
        return combo;
    }

    public void setCombo(List<Object> combo) {
        this.combo = combo;
    }

    public int getSp_applied() {
        return sp_applied;
    }

    public void setSp_applied(int sp_applied) {
        this.sp_applied = sp_applied;
    }

    public double getSp_applied_in_currency() {
        return sp_applied_in_currency;
    }

    public void setSp_applied_in_currency(double sp_applied_in_currency) {
        this.sp_applied_in_currency = sp_applied_in_currency;
    }

    public int getStore_id() {
        return store_id;
    }

    public void setStore_id(int store_id) {
        this.store_id = store_id;
    }

    public int getIs_sure_points_applicable() {
        return is_sure_points_applicable;
    }

    public void setIs_sure_points_applicable(int is_sure_points_applicable) {
        this.is_sure_points_applicable = is_sure_points_applicable;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
