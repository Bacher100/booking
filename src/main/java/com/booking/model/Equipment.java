package com.booking.model;

public class Equipment {
    private int id;
    private String name;
    private String description;
    private String type; // PROJECTOR, MICROPHONE, WHITEBOARD, etc.
    private boolean available;
    private int roomId;
    private String condition; // GOOD, NEEDS_REPAIR, BROKEN
    private String lastMaintenanceDate;
    private String createdAt;

    public Equipment() {}

    public Equipment(String name, String description, String type, int roomId) {
        this.name = name;
        this.description = description;
        this.type = type;
        this.roomId = roomId;
        this.available = true;
        this.condition = "GOOD";
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }

    public String getLastMaintenanceDate() { return lastMaintenanceDate; }
    public void setLastMaintenanceDate(String lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "Equipment{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", available=" + available +
                ", condition='" + condition + '\'' +
                '}';
    }
}
