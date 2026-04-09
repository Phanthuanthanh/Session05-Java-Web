package com.restaurant.b5.common;

public class OrderItem {
    private int id;
    private String name;
    private double unitPrice;
    private int quantity;
    private double subTotal;

    public OrderItem(int id, String name, double unitPrice, int quantity, double subTotal) {
        this.id = id;
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.subTotal = subTotal;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
    public double getSubTotal() { return subTotal; }
}