package com.cts.rsmsjavafxapp;

// class created for variables that the Items would hold which includes the name, code and quantity.
public class Item {
    private String itemName;
    private String itemCode;
    private int quantity;

    public Item(String itemName, String itemCode, int quantity) {
        this.itemName = itemName;
        this.itemCode = itemCode;
        this.quantity = quantity;
    }
// return statements that return the item name code and quantity to the admin user.
    public String getItemName() { return itemName; }
    public String getItemCode() { return itemCode; }
    public int getQuantity() { return quantity; }
}