package com.cts.rsmsjavafxapp;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.sql.*;

// creating the public class
public class AdminLoginController {

    // creating the form fields
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private void login(ActionEvent event) {


    // letting the form access the database to verify the username and password.
        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM admins WHERE username=? AND password=?";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, usernameField.getText());
            stmt.setString(2, passwordField.getText());

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/cts/rsmsjavafxapp/AdminDashboard.fxml"))));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}