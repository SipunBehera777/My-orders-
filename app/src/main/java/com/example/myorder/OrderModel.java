package com.example.myorder;

public class OrderModel {
    private  final String orderId;
    private  final String pickupAddresss;
    private  final String dropAddress;
    private  final String price;

    private  final String status;


    public OrderModel(String orderId, String pickupAddresss, String dropAddress, String price, String status) {
        this.orderId = orderId;
        this.pickupAddresss = pickupAddresss;
        this.dropAddress = dropAddress;
        this.price = price;
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getPickupAddresss() {
        return pickupAddresss;
    }

    public String getDropAddress() {
        return dropAddress;
    }

    public String getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }
}
