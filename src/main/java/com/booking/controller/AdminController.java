package com.booking.controller;

import com.booking.model.Booking;
import com.booking.model.Room;
import com.booking.model.User;
import com.booking.service.BookingService;
import com.booking.service.DatabaseService;
import com.booking.service.RoomService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.List;

public class AdminController {
    @FXML private TableView<Booking> allBookingsTable;
    @FXML private TableView<Room> roomsTable;
    @FXML private Button confirmBookingButton;
    @FXML private Button cancelBookingButton;
    @FXML private Button addRoomButton;
    @FXML private Button editRoomButton;
    @FXML private Button deleteRoomButton;
    @FXML private Label statisticsLabel;

    private DatabaseService dbService = new DatabaseService();
    private BookingService bookingService = new BookingService();
    private RoomService roomService = new RoomService();

    @FXML
    public void initialize() {
        loadAllBookings();
        loadAllRooms();
        updateStatistics();
    }

    @FXML
    public void handleConfirmBooking() {
        Booking selectedBooking = allBookingsTable.getSelectionModel().getSelectedItem();
        if (selectedBooking != null) {
            selectedBooking.setStatus("CONFIRMED");
            if (bookingService.updateBooking(selectedBooking)) {
                showAlert("Success", "Booking confirmed!");
                loadAllBookings();
            }
        } else {
            showAlert("Error", "Please select a booking");
        }
    }

    @FXML
    public void handleCancelBooking() {
        Booking selectedBooking = allBookingsTable.getSelectionModel().getSelectedItem();
        if (selectedBooking != null) {
            if (bookingService.cancelBooking(selectedBooking.getId())) {
                showAlert("Success", "Booking cancelled!");
                loadAllBookings();
            }
        } else {
            showAlert("Error", "Please select a booking");
        }
    }

    @FXML
    public void handleAddRoom() {
        // Open add room dialog
    }

    private void loadAllBookings() {
        List<Booking> bookings = dbService.getAllBookings();
        ObservableList<Booking> observableBookings = FXCollections.observableArrayList(bookings);
        allBookingsTable.setItems(observableBookings);
    }

    private void loadAllRooms() {
        List<Room> rooms = roomService.getAllRooms();
        ObservableList<Room> observableRooms = FXCollections.observableArrayList(rooms);
        roomsTable.setItems(observableRooms);
    }

    private void updateStatistics() {
        List<Booking> allBookings = dbService.getAllBookings();
        long confirmedCount = allBookings.stream()
                .filter(b -> b.getStatus().equals("CONFIRMED"))
                .count();
        statisticsLabel.setText("Total Bookings: " + allBookings.size() +
                " | Confirmed: " + confirmedCount);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
