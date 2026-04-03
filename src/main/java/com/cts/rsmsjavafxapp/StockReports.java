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
import javafx.stage.Stage;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;


// created a public class to hold the stock reports fields
public class StockReports implements Initializable {

    // allow table view to be seen
    @FXML
    private TableView<StockMovement> tableStock;

    // allows table columns to be seen with item name
    @FXML
    private TableColumn<StockMovement, String> colItemName;

    // allows table columns to be seen with item code
    @FXML
    private TableColumn<StockMovement, String> colItemCode;

    // allows table columns to be seen with the respective quantity
    @FXML
    private TableColumn<StockMovement, Integer> colQuantity;

    // allows table columns to be seen with the movement type
    @FXML
    private TableColumn<StockMovement, String> colMovementType;

    // allows table columns to be seen with the time stamp
    @FXML
    private TableColumn<StockMovement, String> colDate;

    private ObservableList<StockMovement> movementsList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colItemCode.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colMovementType.setCellValueFactory(new PropertyValueFactory<>("movementType"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("movementDate"));

        loadStockMovements();
    }
    //    Back button added here
    @FXML
    private void goToAdminDashboard(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/cts/rsmsjavafxapp/AdminDashboard.fxml"))));
    }

    // fetches teh stock movements information from the database
    private void loadStockMovements() {
        movementsList.clear();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT item_name, item_code, quantity, movement_type, movement_date FROM stock_movements";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                movementsList.add(new StockMovement(
                        rs.getString("item_name"),
                        rs.getString("item_code"),
                        rs.getInt("quantity"),
                        rs.getString("movement_type"),
                        rs.getString("movement_date")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        tableStock.setItems(movementsList);
    }
}