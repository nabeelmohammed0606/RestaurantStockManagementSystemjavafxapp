package com.cts.rsmsjavafxapp;

// created StockMovement class to store item name, code, quantity, movement type and date of movement
public class StockMovement {
    private String itemName;
    private String itemCode;
    private int quantity;
    private String movementType;
    private String movementDate;

    public StockMovement(String itemName, String itemCode, int quantity, String movementType, String movementDate) {
        this.itemName = itemName;
        this.itemCode = itemCode;
        this.quantity = quantity;
        this.movementType = movementType;
        this.movementDate = movementDate;
    }
// returns all the required information for the items so the admin can access it.
    public String getItemName() { return itemName; }
    public String getItemCode() { return itemCode; }
    public int getQuantity() { return quantity; }
    public String getMovementType() { return movementType; }
    public String getMovementDate() { return movementDate; }
}