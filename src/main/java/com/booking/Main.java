package com.booking;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root, 600, 400);
            primaryStage.setTitle("Conference Room Booking System");
            primaryStage.setScene(scene);
            primaryStage.show();

            System.out.println("✓ Application started successfully");
        } catch (Exception e) {
            System.out.println("✗ Error starting application: " + e.getMessage());
            System.err.println("Error details:");
            System.err.println(e);
        }
    }

    public static void main(String[] args) {
        System.out.println("✓ Launching application...");
        launch(args);
    }
}