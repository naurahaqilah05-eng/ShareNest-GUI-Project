package com.ShareNest;
import java.util.ArrayList;

public class Owner extends User {
    private ArrayList<Item> items;

    public Owner(String name, String ic, String phoneNumber, String address) {
        super(name, ic, phoneNumber, address, "Owner");
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) { items.add(item); }
    public ArrayList<Item> getItems() { return items; }
}
