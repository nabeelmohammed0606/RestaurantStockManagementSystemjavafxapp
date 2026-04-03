package com.cts.rsmsjavafxapp;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.PreparedStatement;


// UpdateItem class created
public class UpdateItem {

    // displays each respective field
    @FXML
    private TextField itemCodeField;

    @FXML
    private TextField itemNameField;

    @FXML
    private TextField quantityField;

    @FXML
    private Label statusLabel;

    @FXML
    private void updateItem() {
        // allows the items to be updated to the database
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE items SET item_name = ?, quantity = quantity + ? WHERE item_code = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, itemNameField.getText());
            ps.setInt(2, Integer.parseInt(quantityField.getText()));
            ps.setString(3, itemCodeField.getText());

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                statusLabel.setText("Item updated successfully.");
                statusLabel.setStyle("-fx-text-fill: #2ecc71; -fx-font-size: 13px; -fx-font-family: 'Segoe UI';");
                itemCodeField.clear();
                itemNameField.clear();
                quantityField.clear();
            } else {
                statusLabel.setText("Item not found.");
                statusLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 13px; -fx-font-family: 'Segoe UI';");
            }

        } catch (Exception e) {
            statusLabel.setText("Error updating item.");
            statusLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 13px; -fx-font-family: 'Segoe UI';");
            e.printStackTrace();
        }
    }

    // back button implemented to return to the admin dashboard
    @FXML
    private void goToAdminDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/cts/rsmsjavafxapp/AdminDashboard.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) itemCodeField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            statusLabel.setText("Could not open Admin Dashboard.");
            statusLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 13px; -fx-font-family: 'Segoe UI';");
        }
    }
}