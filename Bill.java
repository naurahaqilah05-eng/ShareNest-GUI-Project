package com.ShareNest;

public class Bill {
    private String billId, rentalId;
    private double totalAmount, commissionAmount, finalAmount;
    private final double commissionPercentage = 20.0;

    public Bill(String billId, String rentalId) {
        this.billId = billId;
        this.rentalId = rentalId;
    }

    public void calculateBill(double amount) {
        this.totalAmount = amount;
        this.commissionAmount = amount * (commissionPercentage / 100.0);
        this.finalAmount = amount + commissionAmount;
    }
}
