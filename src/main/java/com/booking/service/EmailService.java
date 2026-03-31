package com.booking.service;

public class EmailService {

    public static boolean sendEmail(String to, String subject, String body) {
        try {
            System.out.println("📧 Sending email to: " + to);
            System.out.println("   Subject: " + subject);
            System.out.println("   Message: " + body);
            return true;
        } catch (Exception e) {
            System.out.println("✗ Error sending email: " + e.getMessage());
            return false;
        }
    }

    public static void sendBookingConfirmation(String email, String roomName, String dateTime) {
        String subject = "Booking Confirmation - " + roomName;
        String body = "Your booking for " + roomName + " has been confirmed for " + dateTime;
        sendEmail(email, subject, body);
    }

    public static void sendBookingReminder(String email, String roomName, String dateTime) {
        String subject = "Booking Reminder - " + roomName;
        String body = "Reminder: Your booking for " + roomName + " is scheduled for " + dateTime;
        sendEmail(email, subject, body);
    }

    public static void sendCancellationNotice(String email, String roomName) {
        String subject = "Booking Cancelled - " + roomName;
        String body = "Your booking for " + roomName + " has been cancelled.";
        sendEmail(email, subject, body);
    }
}