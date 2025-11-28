package com.rebelfoods.eatsure.pojo.surepoints;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OrderItem {
    private String id;
    private String name;
    private Integer quantity;
    private Double price;
    
    @JsonProperty("sure_points_earned")
    private Double surePointsEarned;
    
    @JsonProperty("sure_points_applied")
    private Double surePointsApplied;
    
    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double getSurePointsEarned() {
        return surePointsEarned;
    }

    public void setSurePointsEarned(Double surePointsEarned) {
        this.surePointsEarned = surePointsEarned;
    }

    public Double getSurePointsApplied() {
        return surePointsApplied;
    }

    public void setSurePointsApplied(Double surePointsApplied) {
        this.surePointsApplied = surePointsApplied;
    }
}
