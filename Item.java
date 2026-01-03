package com.ShareNest;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Item {
    private String itemId;
    private String nameItem;
    private double itemPrice;
    private String itemStatus;
    private List<LocalDate> reservedDates;
    private String ownerId;

    public Item(String itemId, String nameItem, double itemPrice, String ownerId) {
        this.itemId = itemId;
        this.nameItem = nameItem;
        this.itemPrice = itemPrice;
        this.ownerId = ownerId;
        this.itemStatus = "Available";
        this.reservedDates = new ArrayList<>();
    }

    public String getItemId() { return itemId; }
    public String getNameItem() { return nameItem; }
    public double getItemPrice() { return itemPrice; }
    public boolean isAvailable(LocalDate date) {
        return !reservedDates.contains(date);
    }

    @Override
    public String toString() {
        return nameItem + " (ID: " + itemId + ") - RM" + itemPrice;
    }
}