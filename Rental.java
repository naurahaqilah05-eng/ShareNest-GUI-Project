package com.ShareNest;

public class Rental {
    private String itemId, itemName;
    private double pricePerDay;

    public Rental(String itemId, String itemName, double pricePerDay) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.pricePerDay = pricePerDay;
    }
}