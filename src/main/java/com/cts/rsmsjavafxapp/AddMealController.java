package com.cts.rsmsjavafxapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.*;
import java.util.*;

//create public class AddMealController
public class AddMealController {

    @FXML
    private TextField mealNameField;

    @FXML
    private TextField priceField;

    @FXML
    private ComboBox<String> itemDropdown;

    @FXML
    private TextField quantityField;

    @FXML
    private ListView<String> ingredientList;

    private Map<Integer, Integer> ingredients = new HashMap<>();
    private Map<String, Integer> nameToId = new HashMap<>();

    @FXML
    public void initialize() {

        try {

            Connection conn = DBConnection.getConnection();
            ResultSet rs = conn.createStatement().executeQuery("SELECT id, item_name FROM items");

            while (rs.next()) {
                itemDropdown.getItems().add(rs.getString("item_name"));
                nameToId.put(rs.getString("item_name"), rs.getInt("id"));
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void addIngredient() {

        String name = itemDropdown.getValue();
        int qty = Integer.parseInt(quantityField.getText());

        int id = nameToId.get(name);

        ingredients.put(id, qty);

        ingredientList.getItems().add(name + " x" + qty);
    }

//    implement back button to enter Admin Dashboard vehicle
     @FXML
     private void goToAdminDashboard(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/cts/rsmsjavafxapp/AdminDashboard.fxml"))));
}


    @FXML
    private void saveMeal() {
// allowing to work with the database after the dbconnection
        try {

            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO meals (meal_name, price) VALUES (?,?)";
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            stmt.setString(1, mealNameField.getText());
            stmt.setDouble(2, Double.parseDouble(priceField.getText()));
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            rs.next();
            int mealId = rs.getInt(1);

            for (Integer itemId : ingredients.keySet()) {
// allowing the scene to insert the information of the new meal into the database
                String insert = "INSERT INTO meal_items (meal_id, item_id, item_quantity) VALUES (?,?,?)";
                PreparedStatement s = conn.prepareStatement(insert);

                s.setInt(1, mealId);
                s.setInt(2, itemId);
                s.setInt(3, ingredients.get(itemId));
                s.executeUpdate();
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}