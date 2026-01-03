package com.ShareNest;

public class Commission {
    private String rentalId;
    private final double percentage = 20.0;
    private double amount; 

    public Commission(String rentalId) {
        this.rentalId = rentalId;
    }

    public void calculateCommission(double totalAmount) {
        this.amount = totalAmount * (percentage / 100.0);
    }
}