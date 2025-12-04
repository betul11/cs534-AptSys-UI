package com.aptsysUI;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    private final ApiClient api = new ApiClient();

    @Override
    public void start(Stage stage) {
        // 1. Create Input Fields
        TextField patientIdField = new TextField("123e4567-e89b-12d3-a456-426614174000"); // Default for demo
        TextField doctorIdField = new TextField("123e4567-e89b-12d3-a456-426614174001");
        TextField timeField = new TextField("2025-12-30T10:00:00");
        TextArea notesArea = new TextArea("Checkup required");
        notesArea.setPrefHeight(60);

        // 2. Create Button & Result Label
        Button bookButton = new Button("Book Appointment");
        Label statusLabel = new Label("Ready...");
        statusLabel.setWrapText(true);

        // 3. Button Logic (Connect UI to Backend)
        bookButton.setOnAction(e -> {
            statusLabel.setText("Sending request...");

            // Call our com.aptsysUI.ApiClient helper
            String result = api.bookAppointment(
                    patientIdField.getText(),
                    doctorIdField.getText(),
                    timeField.getText(),
                    notesArea.getText()
            );

            statusLabel.setText(result);
        });

        // 4. Layout
        VBox layout = new VBox(10); // 10px spacing
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
                new Label("Patient UUID:"), patientIdField,
                new Label("Doctor UUID:"), doctorIdField,
                new Label("Time (YYYY-MM-DDThh:mm:ss):"), timeField,
                new Label("Notes:"), notesArea,
                bookButton,
                new Separator(),
                statusLabel
        );

        // 5. Show Window
        Scene scene = new Scene(layout, 400, 500);
        stage.setTitle("Hospital Appointment Client");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}