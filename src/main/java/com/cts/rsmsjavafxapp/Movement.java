package com.cts.rsmsjavafxapp;

import java.sql.Timestamp;

// created a movement class to track the timestamp, name, code, quantity and movement type
public class Movement {

    private Timestamp movementDate;
    private String itemName;
    private String itemCode;
    private int quantity;
    private String movementType;

    public Movement(Timestamp movementDate, String itemName, String itemCode, int quantity, String movementType) {
        this.movementDate = movementDate;
        this.itemName = itemName;
        this.itemCode = itemCode;
        this.quantity = quantity;
        this.movementType = movementType;
    }

    public Timestamp getMovementDate() {
        return movementDate;
    }

    public String getItemName() {
        return itemName;
    }

    public String getItemCode() {
        return itemCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getMovementType() {
        return movementType;
    }
}