package com.ShareNest;

import java.util.ArrayList;
import java.util.List;

public class Warehouse {
    private String nameWarehouse;
    private String location;
    private List<Item> itemList;

    public Warehouse(String nameWarehouse, String location) {
        this.nameWarehouse = nameWarehouse;
        this.location = location;
        this.itemList = new ArrayList<>();
    }

    public void addItem(Item item) {
        itemList.add(item);
    }

    public void removeItem(Item item) {
        itemList.remove(item);
    }

    public List<Item> getItemList() {
        return itemList;
    }

    public void displayItems() {
        for (Item item : itemList) {
            System.out.println(item);
        }
    }
}