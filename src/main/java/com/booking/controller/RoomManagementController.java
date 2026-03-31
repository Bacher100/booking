package com.booking.controller;

import com.booking.model.Room;
import com.booking.service.RoomService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.List;

public class RoomManagementController {
    @FXML
    private TableView<Room> roomsTable;
    @FXML
    private TableColumn<Room, Integer> roomIdColumn;
    @FXML
    private TableColumn<Room, String> roomNameColumn;
    @FXML
    private TableColumn<Room, String> locationColumn;
    @FXML
    private TableColumn<Room, Integer> capacityColumn;
    @FXML
    private TableColumn<Room, Double> costColumn;
    @FXML
    private TableColumn<Room, String> descriptionColumn;
    @FXML
    private Button addRoomButton;
    @FXML
    private Button editRoomButton;
    @FXML
    private Button deleteRoomButton;
    @FXML
    private Button refreshButton;

    private RoomService roomService = new RoomService();

    @FXML
    public void initialize() {
        System.out.println("✓ RoomManagementController initialized");
        loadRooms();
    }

    @FXML
    public void handleAddRoom() {
        try {
            Dialog<Room> dialog = new Dialog<>();
            dialog.setTitle("Add New Room");
            dialog.setHeaderText("Enter room details");

            GridPane grid = new GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            grid.setStyle("-fx-padding: 20");

            TextField nameField = new TextField();
            nameField.setPromptText("Room Name");

            TextField locationField = new TextField();
            locationField.setPromptText("Location");

            Spinner<Integer> capacitySpinner = new Spinner<>(1, 500, 20);

            TextField costField = new TextField();
            costField.setPromptText("Cost per Hour");

            TextArea descriptionArea = new TextArea();
            descriptionArea.setPromptText("Description");
            descriptionArea.setPrefHeight(80);
            descriptionArea.setWrapText(true);

            grid.add(new Label("Room Name:"), 0, 0);
            grid.add(nameField, 1, 0);
            grid.add(new Label("Location:"), 0, 1);
            grid.add(locationField, 1, 1);
            grid.add(new Label("Capacity:"), 0, 2);
            grid.add(capacitySpinner, 1, 2);
            grid.add(new Label("Cost/Hour:"), 0, 3);
            grid.add(costField, 1, 3);
            grid.add(new Label("Description:"), 0, 4);
            grid.add(descriptionArea, 1, 4);

            dialog.getDialogPane().setContent(grid);

            ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
            dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);

            dialog.setResultConverter(dialogButton -> {
                if (dialogButton == addButtonType) {
                    try {
                        if (nameField.getText().trim().isEmpty()) {
                            showAlert("Error", "Please enter room name");
                            return null;
                        }

                        if (locationField.getText().trim().isEmpty()) {
                            showAlert("Error", "Please enter location");
                            return null;
                        }

                        try {
                            Double.parseDouble(costField.getText());
                        } catch (NumberFormatException e) {
                            showAlert("Error", "Please enter a valid cost");
                            return null;
                        }

                        Room room = new Room(
                                nameField.getText(),
                                locationField.getText(),
                                capacitySpinner.getValue(),
                                descriptionArea.getText(),
                                "",
                                Double.parseDouble(costField.getText())
                        );

                        if (roomService.addRoom(room)) {
                            showAlert("Success", "Room added successfully!");
                            loadRooms();
                        } else {
                            showAlert("Error", "Failed to add room");
                        }
                    } catch (Exception e) {
                        System.out.println("✗ Error adding room: " + e.getMessage());
                        e.printStackTrace();
                    }
                }
                return null;
            });

            dialog.showAndWait();
        } catch (Exception e) {
            System.out.println("✗ Error in handleAddRoom: " + e.getMessage());
            e.printStackTrace();
            showAlert("Error", "An error occurred: " + e.getMessage());
        }
    }

    @FXML
    public void handleEditRoom() {
        try {
            Room selectedRoom = roomsTable.getSelectionModel().getSelectedItem();
            if (selectedRoom == null) {
                showAlert("Error", "Please select a room to edit");
                return;
            }

            Dialog<Room> dialog = new Dialog<>();
            dialog.setTitle("Edit Room");
            dialog.setHeaderText("Edit room details");

            GridPane grid = new GridPane();
            grid.setHgap(10);
            grid.setVgap(10);
            grid.setStyle("-fx-padding: 20");

            TextField nameField = new TextField(selectedRoom.getName());
            TextField locationField = new TextField(selectedRoom.getLocation());
            Spinner<Integer> capacitySpinner = new Spinner<>(1, 500, selectedRoom.getCapacity());
            TextField costField = new TextField(String.valueOf(selectedRoom.getCostPerHour()));
            TextArea descriptionArea = new TextArea(selectedRoom.getDescription());
            descriptionArea.setPrefHeight(80);
            descriptionArea.setWrapText(true);

            grid.add(new Label("Room Name:"), 0, 0);
            grid.add(nameField, 1, 0);
            grid.add(new Label("Location:"), 0, 1);
            grid.add(locationField, 1, 1);
            grid.add(new Label("Capacity:"), 0, 2);
            grid.add(capacitySpinner, 1, 2);
            grid.add(new Label("Cost/Hour:"), 0, 3);
            grid.add(costField, 1, 3);
            grid.add(new Label("Description:"), 0, 4);
            grid.add(descriptionArea, 1, 4);

            dialog.getDialogPane().setContent(grid);

            ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
            dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);

            dialog.setResultConverter(dialogButton -> {
                if (dialogButton == saveButtonType) {
                    try {
                        if (nameField.getText().trim().isEmpty()) {
                            showAlert("Error", "Please enter room name");
                            return null;
                        }

                        try {
                            Double.parseDouble(costField.getText());
                        } catch (NumberFormatException e) {
                            showAlert("Error", "Please enter a valid cost");
                            return null;
                        }

                        selectedRoom.setName(nameField.getText());
                        selectedRoom.setLocation(locationField.getText());
                        selectedRoom.setCapacity(capacitySpinner.getValue());
                        selectedRoom.setCostPerHour(Double.parseDouble(costField.getText()));
                        selectedRoom.setDescription(descriptionArea.getText());

                        if (roomService.updateRoom(selectedRoom)) {
                            showAlert("Success", "Room updated successfully!");
                            loadRooms();
                        } else {
                            showAlert("Error", "Failed to update room");
                        }
                    } catch (Exception e) {
                        System.out.println("✗ Error updating room: " + e.getMessage());
                        e.printStackTrace();
                    }
                }
                return null;
            });

            dialog.showAndWait();
        } catch (Exception e) {
            System.out.println("✗ Error in handleEditRoom: " + e.getMessage());
            e.printStackTrace();
            showAlert("Error", "An error occurred: " + e.getMessage());
        }
    }

    @FXML
    public void handleDeleteRoom() {
        try {
            Room selectedRoom = roomsTable.getSelectionModel().getSelectedItem();
            if (selectedRoom == null) {
                showAlert("Error", "Please select a room to delete");
                return;
            }

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirm Delete");
            alert.setHeaderText("Delete Room");
            alert.setContentText("Are you sure you want to delete: " + selectedRoom.getName() + "?");

            if (alert.showAndWait().get() == ButtonType.OK) {
                selectedRoom.setActive(false);
                if (roomService.updateRoom(selectedRoom)) {
                    showAlert("Success", "Room deleted successfully");
                    loadRooms();
                } else {
                    showAlert("Error", "Failed to delete room");
                }
            }
        } catch (Exception e) {
            System.out.println("✗ Error in handleDeleteRoom: " + e.getMessage());
            e.printStackTrace();
            showAlert("Error", "An error occurred: " + e.getMessage());
        }
    }

    @FXML
    public void handleRefresh() {
        loadRooms();
        showAlert("Info", "Room list refreshed");
    }

    private void loadRooms() {
        try {
            List<Room> rooms = roomService.getAllRooms();
            ObservableList<Room> observableRooms = FXCollections.observableArrayList(rooms);
            roomsTable.setItems(observableRooms);
            System.out.println("✓ Loaded " + rooms.size() + " rooms");
        } catch (Exception e) {
            System.out.println("✗ Error loading rooms: " + e.getMessage());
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