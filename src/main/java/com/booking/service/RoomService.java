package com.booking.service;

import com.booking.model.Room;
import java.util.List;

public class RoomService {
    private DatabaseService dbService;

    public RoomService() {
        this.dbService = new DatabaseService();
    }

    public boolean addRoom(Room room) {
        if (room.getName() == null || room.getName().isEmpty()) {
            return false;
        }
        if (room.getCapacity() <= 0) {
            return false;
        }
        return dbService.addRoom(room);
    }

    public List<Room> getAllRooms() {
        return dbService.getAllRooms();
    }

    public Room getRoomById(int id) {
        return dbService.getRoomById(id);
    }

    public boolean updateRoom(Room room) {
        return dbService.updateRoom(room);
    }

    public List<Room> searchRooms(int capacity) {
        return getAllRooms().stream()
                .filter(r -> r.getCapacity() >= capacity)
                .toList();
    }
}
