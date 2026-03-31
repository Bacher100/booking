package com.booking.service;

import com.booking.model.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class BookingService {
    private DatabaseService dbService;

    public BookingService() {
        this.dbService = new DatabaseService();
    }

    public boolean createBooking(Booking booking) {
        // Validation
        if (booking.getStartTime().isAfter(booking.getEndTime())) {
            System.out.println("Invalid time range");
            return false;
        }

        if (booking.getAttendees() <= 0) {
            System.out.println("Invalid number of attendees");
            return false;
        }

        // Check room availability
        if (!isRoomAvailable(booking.getRoomId(), booking.getStartTime(), booking.getEndTime())) {
            System.out.println("Room is not available for this time");
            return false;
        }

        // Calculate cost
        Room room = dbService.getRoomById(booking.getRoomId());
        if (room != null) {
            long hours = java.time.temporal.ChronoUnit.HOURS.between(
                    booking.getStartTime(), booking.getEndTime()
            );
            booking.setTotalCost(room.getCostPerHour() * hours);
        }

        return dbService.addBooking(booking);
    }

    public boolean isRoomAvailable(int roomId, LocalDateTime startTime, LocalDateTime endTime) {
        List<Booking> bookings = dbService.getBookingsByRoomId(roomId);
        return bookings.stream().noneMatch(b ->
                !b.getStatus().equals("CANCELLED") &&
                        !b.getEndTime().isBefore(startTime) &&
                        !b.getStartTime().isAfter(endTime)
        );
    }

    public List<Booking> getUserBookings(int userId) {
        return dbService.getBookingsByUserId(userId);
    }

    public List<Booking> getRoomBookings(int roomId) {
        return dbService.getBookingsByRoomId(roomId);
    }

    public boolean updateBooking(Booking booking) {
        return dbService.updateBooking(booking);
    }

    public boolean cancelBooking(int bookingId) {
        return dbService.cancelBooking(bookingId);
    }

    public List<Booking> getUpcomingBookings() {
        LocalDateTime now = LocalDateTime.now();
        return dbService.getAllBookings().stream()
                .filter(b -> b.getStartTime().isAfter(now) && b.getStatus().equals("CONFIRMED"))
                .collect(Collectors.toList());
    }
}