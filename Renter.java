package com.ShareNest;

// These imports are required to stop the red errors on List and ArrayList
import java.util.ArrayList;
import java.util.List;

public class Renter extends User {
    private String renterId;
    private List<Item> rentedItems; // Lecturer feedback: Item list belongs here

    // The constructor must match the User class parameters
    public Renter(String name, String ic, String phoneNumber, String address, String renterId) {
        // 'super' calls the User class constructor
        super(name, ic, phoneNumber, address, "Renter");
        this.renterId = renterId;
        this.rentedItems = new ArrayList<>();
    }

    // Method to add a rented item (Logic for the GUI)
    public void addRental(Item item) {
        rentedItems.add(item);
        System.out.println("Item " + item.getNameItem() + " added to renter list.");
    }

    public List<Item> getRentedItems() {
        return rentedItems;
    }

    public String getRenterId() {
        return renterId;
    }
}