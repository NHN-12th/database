package com.dooray.dto;


public class PaymentStatsDto {
    private String paymentMethod;
    private int count;
    private int totalAmount;
    private int avgAmount;


    public PaymentStatsDto(String paymentMethod, int count, int totalAmount, int avgAmount) {
        this.paymentMethod = paymentMethod;
        this.count = count;
        this.totalAmount = totalAmount;
        this.avgAmount = avgAmount;
    }


    public String getPaymentMethod() {
        return paymentMethod;
    }

    public int getCount() {
        return count;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public int getAvgAmount() {
        return avgAmount;
    }
}