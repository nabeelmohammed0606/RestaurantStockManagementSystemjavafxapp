package com.cts.rsmsjavafxapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CustomerPOSLauncher extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/cts/rsmsjavafxapp/CustomerPOS.fxml"));

        Scene scene = new Scene(loader.load());

        stage.setTitle("Restaurant Self Order");

        stage.setScene(scene);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}