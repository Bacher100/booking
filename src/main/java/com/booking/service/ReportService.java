package com.booking.service;

import com.booking.model.Booking;
import com.booking.model.Room;
import java.util.*;
import java.util.stream.Collectors;

public class ReportService {
    private DatabaseService dbService;

    public ReportService() {
        this.dbService = new DatabaseService();
    }

    public Map<String, Integer> getRoomUsageReport() {
        List<Room> rooms = dbService.getAllRooms();
        Map<String, Integer> report = new HashMap<>();

        for (Room room : rooms) {
            List<Booking> bookings = dbService.getBookingsByRoomId(room.getId())
                    .stream()
                    .filter(b -> b.getStatus().equals("CONFIRMED"))
                    .collect(Collectors.toList());
            report.put(room.getName(), bookings.size());
        }

        return report;
    }

    public long getTotalBookings() {
        return dbService.getAllBookings().size();
    }

    public long getConfirmedBookings() {
        return dbService.getAllBookings().stream()
                .filter(b -> b.getStatus().equals("CONFIRMED"))
                .count();
    }

    public long getCancelledBookings() {
        return dbService.getAllBookings().stream()
                .filter(b -> b.getStatus().equals("CANCELLED"))
                .count();
    }

    public double getTotalRevenue() {
        return dbService.getAllBookings().stream()
                .filter(b -> b.getStatus().equals("CONFIRMED"))
                .mapToDouble(Booking::getTotalCost)
                .sum();
    }

    public Map<String, Double> getMonthlyRevenue() {
        Map<String, Double> monthlyRevenue = new TreeMap<>();

        for (Booking booking : dbService.getAllBookings()) {
            if (booking.getStatus().equals("CONFIRMED")) {
                String month = booking.getCreatedAt().substring(0, 7); // YYYY-MM
                monthlyRevenue.put(month, monthlyRevenue.getOrDefault(month, 0.0) + booking.getTotalCost());
            }
        }

        return monthlyRevenue;
    }
}