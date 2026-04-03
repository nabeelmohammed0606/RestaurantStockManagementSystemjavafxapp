package com.cts.rsmsjavafxapp;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
// adding the public class
public class AdminDashboardController {

    // allowing access to the AddMeal scene
    @FXML
    private void goToAddMeal(ActionEvent event) throws Exception {
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/cts/rsmsjavafxapp/AddMeal.fxml"))));
    }

    // allowing access to the StockReports scene
    @FXML
    private void goToStock(ActionEvent event) throws Exception {
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/cts/rsmsjavafxapp/StockReports.fxml"))));
    }

    // allowing access to the InventoryTable scene
    @FXML
    private void goToInventory(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/cts/rsmsjavafxapp/InventoryTable.fxml"))));
    }

    // allowing access to the RegisterItem scene
    @FXML
    private void goToRegisterItem(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/cts/rsmsjavafxapp/RegisterItem.fxml"))));
    }

    // allowing access to the UpdateItem scene
    @FXML
    private void goToUpdateItem(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/cts/rsmsjavafxapp/UpdateItem.fxml"))));
    }
}