package com.cts.rsmsjavafxapp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;


// creation of class
public class InventoryTable implements Initializable {
// allows fiews of the table, item name, item code and quantity
    @FXML
    private TableView<Item> tableInventory;

    @FXML
    private TableColumn<Item, String> colItemName;

    @FXML
    private TableColumn<Item, String> colItemCode;

    @FXML
    private TableColumn<Item, Integer> colQuantity;

    private ObservableList<Item> itemsList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colItemCode.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        loadInventory();
    }


    // back button that takes admin back to the admin dashboard.
    @FXML
    private void goToAdminDashboard(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/cts/rsmsjavafxapp/AdminDashboard.fxml"))));
    }

    // function that loads the inventory that
    private void loadInventory() {
        itemsList.clear();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT item_name, item_code, quantity FROM items";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                itemsList.add(new Item(
                        rs.getString("item_name"),
                        rs.getString("item_code"),
                        rs.getInt("quantity")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        tableInventory.setItems(itemsList);
    }
}