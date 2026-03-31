package com.booking.model;

public class Notification {
    private int id;
    private int userId;
    private String type; // EMAIL, SMS, PUSH
    private String subject;
    private String message;
    private boolean sent;
    private String sentAt;
    private String createdAt;

    public Notification() {}

    public Notification(int userId, String type, String subject, String message) {
        this.userId = userId;
        this.type = type;
        this.subject = subject;
        this.message = message;
        this.sent = false;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public boolean isSent() { return sent; }
    public void setSent(boolean sent) { this.sent = sent; }

    public String getSentAt() { return sentAt; }
    public void setSentAt(String sentAt) { this.sentAt = sentAt; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "Notification{" +
                "id=" + id +
                ", userId=" + userId +
                ", type='" + type + '\'' +
                ", subject='" + subject + '\'' +
                '}';
    }
}
