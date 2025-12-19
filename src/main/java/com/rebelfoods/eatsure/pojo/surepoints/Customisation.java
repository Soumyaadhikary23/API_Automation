package com.rebelfoods.eatsure.pojo.surepoints;

public class Customisation {

    private int customisation_id;
    private String name;
    private double price;
    private double offer_price;
    private int offer_price_used;
    private double cart_display_price;
    private double cart_display_offer_price;
    private boolean is_price_validated;
    private int is_available;
    private boolean is_product_available;
    private int is_back_calculate_tax;
    private int tax_category;
    private String switch_off_msg;
    private int is_switched_off;
    private boolean is_variation;

    public int getCustomisation_id() {
        return customisation_id;
    }

    public void setCustomisation_id(int customisation_id) {
        this.customisation_id = customisation_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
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

    public double getCart_display_price() {
        return cart_display_price;
    }

    public void setCart_display_price(double cart_display_price) {
        this.cart_display_price = cart_display_price;
    }

    public double getCart_display_offer_price() {
        return cart_display_offer_price;
    }

    public void setCart_display_offer_price(double cart_display_offer_price) {
        this.cart_display_offer_price = cart_display_offer_price;
    }

    public boolean isIs_price_validated() {
        return is_price_validated;
    }

    public void setIs_price_validated(boolean is_price_validated) {
        this.is_price_validated = is_price_validated;
    }

    public int getIs_available() {
        return is_available;
    }

    public void setIs_available(int is_available) {
        this.is_available = is_available;
    }

    public boolean isIs_product_available() {
        return is_product_available;
    }

    public void setIs_product_available(boolean is_product_available) {
        this.is_product_available = is_product_available;
    }

    public int getIs_back_calculate_tax() {
        return is_back_calculate_tax;
    }

    public void setIs_back_calculate_tax(int is_back_calculate_tax) {
        this.is_back_calculate_tax = is_back_calculate_tax;
    }

    public int getTax_category() {
        return tax_category;
    }

    public void setTax_category(int tax_category) {
        this.tax_category = tax_category;
    }

    public String getSwitch_off_msg() {
        return switch_off_msg;
    }

    public void setSwitch_off_msg(String switch_off_msg) {
        this.switch_off_msg = switch_off_msg;
    }

    public int getIs_switched_off() {
        return is_switched_off;
    }

    public void setIs_switched_off(int is_switched_off) {
        this.is_switched_off = is_switched_off;
    }

    public boolean isIs_variation() {
        return is_variation;
    }

    public void setIs_variation(boolean is_variation) {
        this.is_variation = is_variation;
    }
}
