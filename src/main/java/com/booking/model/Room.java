package com.booking.model;

public class Room {
    private int id;
    private String name;
    private String location;
    private int capacity;
    private String description;
    private String equipmentList;
    private double costPerHour;
    private boolean active;
    private String createdAt;

    public Room() {}

    public Room(String name, String location, int capacity, String description,
                String equipmentList, double costPerHour) {
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.description = description;
        this.equipmentList = equipmentList;
        this.costPerHour = costPerHour;
        this.active = true;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getEquipmentList() { return equipmentList; }
    public void setEquipmentList(String equipmentList) { this.equipmentList = equipmentList; }

    public double getCostPerHour() { return costPerHour; }
    public void setCostPerHour(double costPerHour) { this.costPerHour = costPerHour; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "Room{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", capacity=" + capacity +
                ", costPerHour=" + costPerHour +
                '}';
    }
}