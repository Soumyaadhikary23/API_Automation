package com.rebelfoods.eatsure.pojo.surepoints;

import java.util.List;

public class Product {
    private double cart_display_offer_price;
    private double cart_display_price;
    private long customer_id;
    private List<CustomisationGroup> customisations_groups;
    private int is_customizable;
    private List<Object> offer_data;
    private double offer_price;
    private int offer_price_used;
    private List<Object> offer_tags;
    private int preparation_time;
    private double price;
    private int product_id;
    private String product_name;
    private int quantity;
    private int sure_offer_price;
    private long timestamp;
    private int is_veg;

    public double getCart_display_offer_price() {
        return cart_display_offer_price;
    }

    public void setCart_display_offer_price(double cart_display_offer_price) {
        this.cart_display_offer_price = cart_display_offer_price;
    }

    public double getCart_display_price() {
        return cart_display_price;
    }

    public void setCart_display_price(double cart_display_price) {
        this.cart_display_price = cart_display_price;
    }

    public long getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(long customer_id) {
        this.customer_id = customer_id;
    }

    public List<CustomisationGroup> getCustomisations_groups() {
        return customisations_groups;
    }

    public void setCustomisations_groups(List<CustomisationGroup> customisations_groups) {
        this.customisations_groups = customisations_groups;
    }

    public int getIs_customizable() {
        return is_customizable;
    }

    public void setIs_customizable(int is_customizable) {
        this.is_customizable = is_customizable;
    }

    public List<Object> getOffer_data() {
        return offer_data;
    }

    public void setOffer_data(List<Object> offer_data) {
        this.offer_data = offer_data;
    }

    public double getOffer_price() {
        return offer_price;
    }

    public void setOffer_price(double offer_price) {
        this.offer_price = offer_price;
    }

    public int getOffer_price_used() {
        return offer_price_used;
    }

    public void setOffer_price_used(int offer_price_used) {
        this.offer_price_used = offer_price_used;
    }

    public List<Object> getOffer_tags() {
        return offer_tags;
    }

    public void setOffer_tags(List<Object> offer_tags) {
        this.offer_tags = offer_tags;
    }

    public int getPreparation_time() {
        return preparation_time;
    }

    public void setPreparation_time(int preparation_time) {
        this.preparation_time = preparation_time;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getSure_offer_price() {
        return sure_offer_price;
    }

    public void setSure_offer_price(int sure_offer_price) {
        this.sure_offer_price = sure_offer_price;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public int getIs_veg() {
        return is_veg;
    }

    public void setIs_veg(int is_veg) {
        this.is_veg = is_veg;
    }
}
