package com.booking.controller;

import com.booking.model.User;
import com.booking.model.Booking;
import com.booking.model.Room;
import com.booking.service.BookingService;
import com.booking.service.RoomService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDateTime;
import java.util.List;

public class BookingController {
    @FXML private ComboBox<Room> roomComboBox;
    @FXML private DatePicker dateField;
    @FXML private Spinner<Integer> startHourSpinner;
    @FXML private Spinner<Integer> endHourSpinner;
    @FXML private TextField purposeField;
    @FXML private Spinner<Integer> attendeesSpinner;
    @FXML private TextArea equipmentArea;
    @FXML private Button bookButton;
    @FXML private Button cancelButton;

    private User currentUser;
    private BookingService bookingService = new BookingService();
    private RoomService roomService = new RoomService();

    @FXML
    public void initialize() {
        loadRooms();
        setupSpinners();
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    private void loadRooms() {
        List<Room> rooms = roomService.getAllRooms();
        ObservableList<Room> roomList = FXCollections.observableArrayList(rooms);
        roomComboBox.setItems(roomList);
    }

    private void setupSpinners() {
        startHourSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 9));
        endHourSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 10));
        attendeesSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 500, 5));
    }

    @FXML
    public void handleBook() {
        Room selectedRoom = roomComboBox.getValue();
        if (selectedRoom == null) {
            showAlert("Error", "Please select a room");
            return;
        }

        if (dateField.getValue() == null) {
            showAlert("Error", "Please select a date");
            return;
        }

        if (purposeField.getText().isEmpty()) {
            showAlert("Error", "Please enter the purpose of the booking");
            return;
        }

        LocalDateTime startTime = dateField.getValue().atTime(
                startHourSpinner.getValue(), 0
        );
        LocalDateTime endTime = dateField.getValue().atTime(
                endHourSpinner.getValue(), 0
        );

        Booking booking = new Booking(
                currentUser.getId(),
                selectedRoom.getId(),
                startTime,
                endTime,
                purposeField.getText(),
                attendeesSpinner.getValue(),
                equipmentArea.getText()
        );

        if (bookingService.createBooking(booking)) {
            showAlert("Success", "Booking created successfully!");
            closeWindow();
        } else {
            showAlert("Error", "Failed to create booking. Room might not be available.");
        }
    }

    @FXML
    public void handleCancel() {
        closeWindow();
    }

    private void closeWindow() {
        javafx.stage.Stage stage = (javafx.stage.Stage) cancelButton.getScene().getWindow();
        stage.close();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
