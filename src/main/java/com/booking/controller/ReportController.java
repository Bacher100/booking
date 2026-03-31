package com.booking.controller;

import com.booking.service.DatabaseService;
import com.booking.model.Booking;
import com.booking.model.Room;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ReportController {
    @FXML private TableView<Map<String, Object>> roomUsageTable;
    @FXML private TableView<Map<String, Object>> monthlyStatsTable;
    @FXML private Label totalBookingsLabel;
    @FXML private Label confirmedBookingsLabel;
    @FXML private Label cancelledBookingsLabel;

    private DatabaseService dbService = new DatabaseService();

    @FXML
    public void initialize() {
        loadReports();
    }

    @FXML
    public void handleGenerateReport() {
        loadReports();
        showAlert("Success", "Reports generated successfully");
    }

    @FXML
    public void handleExportPDF() {
        showAlert("Info", "Exporting to PDF...");
        // Implement PDF export using iText or Apache PDFBox
    }

    @FXML
    public void handleExportCSV() {
        showAlert("Info", "Exporting to CSV...");
        // Implement CSV export
    }

    private void loadReports() {
        List<Booking> allBookings = dbService.getAllBookings();

        // Update statistics
        totalBookingsLabel.setText(String.valueOf(allBookings.size()));
        long confirmedCount = allBookings.stream()
                .filter(b -> b.getStatus().equals("CONFIRMED"))
                .count();
        confirmedBookingsLabel.setText(String.valueOf(confirmedCount));

        long cancelledCount = allBookings.stream()
                .filter(b -> b.getStatus().equals("CANCELLED"))
                .count();
        cancelledBookingsLabel.setText(String.valueOf(cancelledCount));

        loadRoomUsageReport();
        loadMonthlyStatsReport();
    }

    private void loadRoomUsageReport() {
        List<Room> rooms = dbService.getAllRooms();
        List<Map<String, Object>> roomUsageData = new ArrayList<>();

        for (Room room : rooms) {
            List<Booking> roomBookings = dbService.getBookingsByRoomId(room.getId())
                    .stream()
                    .filter(b -> b.getStatus().equals("CONFIRMED"))
                    .collect(Collectors.toList());

            Map<String, Object> row = new HashMap<>();
            row.put("roomName", room.getName());
            row.put("bookingCount", roomBookings.size());

            double avgDuration = roomBookings.isEmpty() ? 0 :
                    roomBookings.stream()
                            .mapToLong(b -> java.time.temporal.ChronoUnit.HOURS
                                    .between(b.getStartTime(), b.getEndTime()))
                            .average()
                            .orElse(0);
            row.put("avgDuration", String.format("%.2f", avgDuration));

            double utilization = (roomBookings.size() * 100.0) / 30; // Assume 30 days
            row.put("utilization", String.format("%.2f%%", utilization));

            roomUsageData.add(row);
        }

        ObservableList<Map<String, Object>> observableData =
                FXCollections.observableArrayList(roomUsageData);
        roomUsageTable.setItems(observableData);
    }

    private void loadMonthlyStatsReport() {
        List<Booking> allBookings = dbService.getAllBookings();
        Map<String, Integer> monthlyCounts = new TreeMap<>();
        Map<String, Double> monthlyRevenue = new TreeMap<>();

        for (Booking booking : allBookings) {
            if (booking.getStatus().equals("CONFIRMED")) {
                String monthKey = booking.getStartTime().getYear() + "-" +
                        String.format("%02d", booking.getStartTime().getMonthValue());
                monthlyCounts.put(monthKey, monthlyCounts.getOrDefault(monthKey, 0) + 1);
                monthlyRevenue.put(monthKey, monthlyRevenue.getOrDefault(monthKey, 0.0) +
                        booking.getTotalCost());
            }
        }

        List<Map<String, Object>> monthlyData = new ArrayList<>();
        for (String month : monthlyCounts.keySet()) {
            Map<String, Object> row = new HashMap<>();
            row.put("month", month);
            row.put("count", monthlyCounts.get(month));
            row.put("revenue", String.format("$%.2f", monthlyRevenue.get(month)));
            monthlyData.add(row);
        }

        ObservableList<Map<String, Object>> observableData =
                FXCollections.observableArrayList(monthlyData);
        monthlyStatsTable.setItems(observableData);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}