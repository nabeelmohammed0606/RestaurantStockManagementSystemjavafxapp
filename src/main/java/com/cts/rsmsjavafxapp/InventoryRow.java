package com.cts.rsmsjavafxapp;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

// created a class that allows the inventory row to be displayed
public class InventoryRow {

    private StringProperty item = new SimpleStringProperty();
    private StringProperty itemNumber = new SimpleStringProperty();
    private StringProperty quantity = new SimpleStringProperty();

    public StringProperty itemProperty() {
        return item;
    }

    public StringProperty itemNumberProperty() {
        return itemNumber;
    }

    public StringProperty quantityProperty() {
        return quantity;
    }
}