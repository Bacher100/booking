package com.booking.controller;

import com.booking.model.Equipment;
import com.booking.service.EquipmentService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.List;

public class EquipmentController {
    @FXML
    private TableView<Equipment> equipmentTable;
    @FXML
    private TableColumn<Equipment, Integer> equipmentIdColumn;
    @FXML
    private TableColumn<Equipment, String> equipmentNameColumn;
    @FXML
    private TableColumn<Equipment, String> typeColumn;
    @FXML
    private TableColumn<Equipment, String> roomColumn;
    @FXML
    private TableColumn<Equipment, String> conditionColumn;
    @FXML
    private TableColumn<Equipment, Boolean> availableColumn;
    @FXML
    private Button addEquipmentButton;
    @FXML
    private Button reportIssueButton;
    @FXML
    private Button refreshButton;

    private EquipmentService equipmentService = new EquipmentService();

    @FXML
    public void initialize() {
        System.out.println("✓ EquipmentController initialized");
        loadEquipment();
    }

    @FXML
    public void handleAddEquipment() {
        Dialog<Equipment> dialog = new Dialog<>();
        dialog.setTitle("Add Equipment");
        dialog.setHeaderText("Enter equipment details");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setStyle("-fx-padding: 20");

        TextField nameField = new TextField();
        nameField.setPromptText("Equipment Name");

        ComboBox<String> typeCombo = new ComboBox<>();
        typeCombo.setItems(FXCollections.observableArrayList(
                "PROJECTOR", "MICROPHONE", "WHITEBOARD", "CONFERENCE_PHONE", "CAMERA", "OTHER"
        ));

        Spinner<Integer> roomSpinner = new Spinner<>(1, 100, 1);

        TextArea descriptionArea = new TextArea();
        descriptionArea.setPromptText("Description");
        descriptionArea.setPrefHeight(80);
        descriptionArea.setWrapText(true);

        grid.add(new Label("Equipment Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Type:"), 0, 1);
        grid.add(typeCombo, 1, 1);
        grid.add(new Label("Room ID:"), 0, 2);
        grid.add(roomSpinner, 1, 2);
        grid.add(new Label("Description:"), 0, 3);
        grid.add(descriptionArea, 1, 3);

        dialog.getDialogPane().setContent(grid);

        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                try {
                    if (nameField.getText().trim().isEmpty()) {
                        showAlert("Error", "Please enter equipment name");
                        return null;
                    }

                    if (typeCombo.getValue() == null) {
                        showAlert("Error", "Please select an equipment type");
                        return null;
                    }

                    Equipment equipment = new Equipment(
                            nameField.getText(),
                            descriptionArea.getText(),
                            typeCombo.getValue(),
                            roomSpinner.getValue()
                    );

                    if (equipmentService.addEquipment(equipment)) {
                        showAlert("Success", "Equipment added successfully!");
                        loadEquipment();
                    } else {
                        showAlert("Error", "Failed to add equipment");
                    }
                } catch (Exception e) {
                    System.out.println("✗ Error adding equipment: " + e.getMessage());
                    e.printStackTrace();
                    showAlert("Error", "An error occurred: " + e.getMessage());
                }
            }
            return null;
        });

        dialog.showAndWait();
    }

    @FXML
    public void handleReportIssue() {
        try {
            Equipment selectedEquipment = equipmentTable.getSelectionModel().getSelectedItem();
            if (selectedEquipment == null) {
                showAlert("Error", "Please select equipment to report");
                return;
            }

            Dialog<String> dialog = new Dialog<>();
            dialog.setTitle("Report Equipment Issue");
            dialog.setHeaderText("Report issue for: " + selectedEquipment.getName());

            GridPane grid = new GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            grid.setStyle("-fx-padding: 20");

            TextArea issueArea = new TextArea();
            issueArea.setPromptText("Describe the issue");
            issueArea.setPrefHeight(100);
            issueArea.setWrapText(true);

            grid.add(new Label("Issue Description:"), 0, 0);
            grid.add(issueArea, 0, 1);

            dialog.getDialogPane().setContent(grid);

            ButtonType submitButtonType = new ButtonType("Submit", ButtonBar.ButtonData.OK_DONE);
            dialog.getDialogPane().getButtonTypes().addAll(submitButtonType, ButtonType.CANCEL);

            dialog.setResultConverter(dialogButton -> {
                if (dialogButton == submitButtonType) {
                    try {
                        selectedEquipment.setCondition("NEEDS_REPAIR");
                        selectedEquipment.setAvailable(false);

                        if (equipmentService.updateEquipment(selectedEquipment)) {
                            showAlert("Success", "Issue reported successfully");
                            loadEquipment();
                        } else {
                            showAlert("Error", "Failed to report issue");
                        }
                    } catch (Exception e) {
                        System.out.println("✗ Error reporting issue: " + e.getMessage());
                        e.printStackTrace();
                    }
                }
                return null;
            });

            dialog.showAndWait();
        } catch (Exception e) {
            System.out.println("✗ Error in handleReportIssue: " + e.getMessage());
            e.printStackTrace();
            showAlert("Error", "An error occurred: " + e.getMessage());
        }
    }

    @FXML
    public void handleRefresh() {
        loadEquipment();
        showAlert("Info", "Equipment list refreshed");
    }

    private void loadEquipment() {
        try {
            // Note: You need to add getAllEquipment() method to EquipmentService
            // For now, this is a placeholder
            System.out.println("✓ Loading equipment...");

            // If you have a method to get all equipment, use it like this:
            // List<Equipment> equipmentList = equipmentService.getAllEquipment();
            // ObservableList<Equipment> observableEquipment = FXCollections.observableArrayList(equipmentList);
            // equipmentTable.setItems(observableEquipment);
        } catch (Exception e) {
            System.out.println("✗ Error loading equipment: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}