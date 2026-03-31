package com.booking.controller;

import com.booking.model.User;
import com.booking.model.Booking;
import com.booking.model.Room;
import com.booking.service.BookingService;
import com.booking.service.RoomService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.Stage;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

public class DashboardController {
    @FXML
    private Label welcomeLabel;
    @FXML
    private Button bookingButton;
    @FXML
    private Button myBookingsButton;
    @FXML
    private Button roomsButton;
    @FXML
    private Button equipmentButton;
    @FXML
    private Button logoutButton;
    @FXML
    private TableView<Booking> bookingsTable;
    @FXML
    private TableColumn<Booking, Integer> bookingIdColumn;
    @FXML
    private TableColumn<Booking, String> roomNameColumn;
    @FXML
    private TableColumn<Booking, String> statusColumn;
    @FXML
    private TableColumn<Booking, LocalDateTime> startTimeColumn;
    @FXML
    private TableColumn<Booking, LocalDateTime> endTimeColumn;

    private User currentUser;
    private BookingService bookingService = new BookingService();
    private RoomService roomService = new RoomService();

    @FXML
    public void initialize() {
        System.out.println("✓ DashboardController initialized");
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
        if (welcomeLabel != null) {
            welcomeLabel.setText("Welcome, " + user.getFullName() + " (" + user.getRole() + ")");
        }
        loadUserBookings();
    }

    @FXML
    public void handleBooking() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/booking.fxml"));
            Parent root = loader.load();
            BookingController controller = loader.getController();

            if (controller != null) {
                controller.setCurrentUser(currentUser);
                // Ne pas appeler setBookingService si la méthode n'existe pas
                // controller.setBookingService(bookingService);
            }

            Stage stage = new Stage();
            stage.setTitle("Create Booking");
            stage.setScene(new Scene(root, 700, 650));
            stage.showAndWait();

            loadUserBookings();
        } catch (IOException e) {
            System.out.println("✗ Error loading booking window: " + e.getMessage());
            e.printStackTrace();
            showAlert("Error", "Failed to load booking window");
        }
    }

    @FXML
    public void handleMyBookings() {
        loadUserBookings();
        showAlert("Info", "Bookings refreshed");
    }

    @FXML
    public void handleRooms() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/room_management.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Room Management");
            stage.setScene(new Scene(root, 900, 600));
            stage.show();
        } catch (IOException e) {
            System.out.println("✗ Error loading room management: " + e.getMessage());
            e.printStackTrace();
            showAlert("Error", "Failed to load room management");
        }
    }

    @FXML
    public void handleEquipment() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/equipment.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Equipment Management");
            stage.setScene(new Scene(root, 900, 600));
            stage.show();
        } catch (IOException e) {
            System.out.println("✗ Error loading equipment management: " + e.getMessage());
            e.printStackTrace();
            showAlert("Error", "Failed to load equipment management");
        }
    }

    @FXML
    public void handleLogout() {
        try {
            Stage stage = (Stage) logoutButton.getScene().getWindow();
            stage.close();
        } catch (Exception e) {
            System.out.println("✗ Error logging out: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void loadUserBookings() {
        try {
            if (currentUser != null) {
                List<Booking> bookings = bookingService.getUserBookings(currentUser.getId());
                ObservableList<Booking> observableBookings = FXCollections.observableArrayList(bookings);
                if (bookingsTable != null) {
                    bookingsTable.setItems(observableBookings);
                }
                System.out.println("✓ Loaded " + bookings.size() + " bookings");
            }
        } catch (Exception e) {
            System.out.println("✗ Error loading bookings: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void showAlert(String title, String message) {
        try {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        } catch (Exception e) {
            System.out.println("✗ Error showing alert: " + e.getMessage());
            e.printStackTrace();
        }
    }
}