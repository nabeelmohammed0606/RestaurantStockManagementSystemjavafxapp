package com.cts.rsmsjavafxapp;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

// created a StockRow class for the stocks to be displayed
public class StockRow {

    // creates date, item, code, quantity, unit and status variables
    private StringProperty date = new SimpleStringProperty();
    private StringProperty item = new SimpleStringProperty();
    private StringProperty code = new SimpleStringProperty();
    private StringProperty quantity = new SimpleStringProperty();
    private StringProperty unit = new SimpleStringProperty();
    private StringProperty status = new SimpleStringProperty();

    // displays date, item, code, quantity, unit and status variables
    public StringProperty dateProperty() { return date; }
    public StringProperty itemProperty() { return item; }
    public StringProperty codeProperty() { return code; }
    public StringProperty quantityProperty() { return quantity; }
    public StringProperty unitProperty() { return unit; }
    public StringProperty statusProperty() { return status; }
}