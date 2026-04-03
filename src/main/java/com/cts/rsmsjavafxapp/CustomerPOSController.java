package com.cts.rsmsjavafxapp;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

// created public class CustomerPOSController
public class CustomerPOSController {

    @FXML
    private VBox mealsContainer;

    @FXML
    private ListView<String> cartList;

    @FXML
    private Label totalLabel;

    private double total = 0;

    private Map<Integer, Integer> cart = new HashMap<>();

    @FXML
    public void initialize() {
        loadMeals();
    }

    private void loadMeals() {

        mealsContainer.getChildren().clear();

        // lets the customerPOS interact with the database
        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT id, meal_name, price FROM meals";

            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                int mealId = rs.getInt("id");
                String mealName = rs.getString("meal_name");
                double price = rs.getDouble("price");

                Button btn = new Button(mealName + " - $" + price);
                btn.setPrefWidth(250);
                btn.setPrefHeight(60);

                btn.setOnAction(e -> {
                    addToCart(mealName, price);
                    cart.put(mealId, cart.getOrDefault(mealId, 0) + 1);
                });

                mealsContainer.getChildren().add(btn);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addToCart(String name, double price) {

        cartList.getItems().add(name + " - $" + price);

        total += price;
        totalLabel.setText("Total: $" + String.format("%.2f", total));
    }

    // function created to allow customers to place orders
    @FXML
    private void placeOrder() {

        try {

            Connection conn = DBConnection.getConnection();

            for (Integer mealId : cart.keySet()) {

                int mealQty = cart.get(mealId);

                String mealName = getMealName(mealId);

                String sql =
                        "SELECT mi.item_id, mi.item_quantity, i.item_name, i.item_code " +
                                "FROM meal_items mi " +
                                "JOIN items i ON mi.item_id = i.id " +
                                "WHERE mi.meal_id = ?";

                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, mealId);

                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {

                    int itemId = rs.getInt("item_id");
                    int baseQty = rs.getInt("item_quantity");
                    int totalQty = baseQty * mealQty;

                    String itemName = rs.getString("item_name");
                    String itemCode = rs.getString("item_code");

                    String update = "UPDATE items SET quantity = quantity - ? WHERE id = ?";
                    PreparedStatement updateStmt = conn.prepareStatement(update);
                    updateStmt.setInt(1, totalQty);
                    updateStmt.setInt(2, itemId);
                    updateStmt.executeUpdate();

                    String log =
                            "INSERT INTO stock_movements (item_id,item_name,item_code,quantity,movement_type,meal_name) " +
                                    "VALUES (?,?,?,?,?,?)";

                    PreparedStatement logStmt = conn.prepareStatement(log);
                    logStmt.setInt(1, itemId);
                    logStmt.setString(2, itemName);
                    logStmt.setString(3, itemCode);
                    logStmt.setInt(4, totalQty);
                    logStmt.setString(5, "SALE");
                    logStmt.setString(6, mealName);
                    logStmt.executeUpdate();
                }
            }

            conn.close();

            cart.clear();
            cartList.getItems().clear();
            total = 0;
            totalLabel.setText("Total: $0.00");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // allows the meal name to be shown ( it fetches from the database ).
    private String getMealName(int mealId) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT meal_name FROM meals WHERE id = ?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, mealId);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getString("meal_name");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "Unknown";
    }

    // function to allow the total to update
    private void updateTotal() {
        total = 0;
        for (String item : cartList.getItems()) {
            // Each item is formatted as "MealName - $price"
            String priceStr = item.substring(item.lastIndexOf("$") + 1);
            total += Double.parseDouble(priceStr);
        }
        totalLabel.setText("Total: $" + String.format("%.2f", total));
    }
// remove selected items function
    @FXML
    private void removeSelectedItem() {
        int selectedIndex = cartList.getSelectionModel().getSelectedIndex();
        if (selectedIndex >= 0) {
            cartList.getItems().remove(selectedIndex);
            updateTotal();
        }
    }
// clear cart function
    @FXML
    private void clearCart() {
        cartList.getItems().clear();
        updateTotal();
    }
// open admin from CustomerPOS function
    @FXML
    private void openAdmin() {

        try {

            Stage stage = new Stage();
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/cts/rsmsjavafxapp/AdminLogin.fxml"))));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}