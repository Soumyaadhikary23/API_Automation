package com.rebelfoods.eatsure.pojo.surepoints;

public class Shipment {

    private int store_id;
    private String title;
    private String pdt_label;
    private String special_instructions;
    private int is_available;
    private boolean is_store_closed;

    public int getStore_id() {
        return store_id;
    }

    public void setStore_id(int store_id) {
        this.store_id = store_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPdt_label() {
        return pdt_label;
    }

    public void setPdt_label(String pdt_label) {
        this.pdt_label = pdt_label;
    }

    public String getSpecial_instructions() {
        return special_instructions;
    }

    public void setSpecial_instructions(String special_instructions) {
        this.special_instructions = special_instructions;
    }

    public int getIs_available() {
        return is_available;
    }

    public void setIs_available(int is_available) {
        this.is_available = is_available;
    }

    public boolean isIs_store_closed() {
        return is_store_closed;
    }

    public void setIs_store_closed(boolean is_store_closed) {
        this.is_store_closed = is_store_closed;
    }
}
