package com.cts.rsmsjavafxapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;

// class to register items (ingredients or drink items)
public class RegisterItem {
// initialized form fields
    @FXML
    private TextField itemNameField;

    @FXML
    private TextField itemCodeField;

    @FXML
    private TextField quantityField;

    @FXML
    private void goToAdminDashboard(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/cts/rsmsjavafxapp/AdminDashboard.fxml"))));
    }

    @FXML
    private void registerItem() {

        try {

            // Connect to database
            Connection conn = DBConnection.getConnection();

            // SQL insert query
            String sql = "INSERT INTO items (item_name, item_code, quantity) VALUES (?, ?, ?)";

            // Prepare statement
            PreparedStatement ps = conn.prepareStatement(sql);

            // Set values from form
            ps.setString(1, itemNameField.getText());
            ps.setString(2, itemCodeField.getText());
            ps.setInt(3, Integer.parseInt(quantityField.getText()));

            // Execute query
            ps.executeUpdate();

            System.out.println("Item Registered Successfully!");

            // Clear fields after inserting
            itemNameField.clear();
            itemCodeField.clear();
            quantityField.clear();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}