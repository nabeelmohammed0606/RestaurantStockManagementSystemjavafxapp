package com.cts.rsmsjavafxapp;

// create CartItem class
public class CartItem {
    // creating the variables that would hold the information in the carts.
    private int itemId;
    private String itemName;
    private String itemCode;
    private int quantity;
    private double price;

    public CartItem(int itemId,String itemName,String itemCode,int quantity,double price) {
        this.itemId=itemId;
        this.itemName=itemName;
        this.itemCode=itemCode;
        this.quantity=quantity;
        this.price=price;
    }

    public int getItemId() { return itemId; }

    public String getItemName() { return itemName; }

    public String getItemCode() { return itemCode; }

    public int getQuantity() { return quantity; }

    public double getPrice() { return price; }
}