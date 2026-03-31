package com.booking.service;

import com.booking.model.Equipment;
import java.util.List;

public class EquipmentService {
    private DatabaseService dbService;

    public EquipmentService() {
        this.dbService = new DatabaseService();
    }

    public boolean addEquipment(Equipment equipment) {
        if (equipment.getName() == null || equipment.getName().isEmpty()) {
            return false;
        }
        return dbService.addEquipment(equipment);
    }

    public List<Equipment> getEquipmentByRoomId(int roomId) {
        return dbService.getEquipmentByRoomId(roomId);
    }

    public boolean updateEquipment(Equipment equipment) {
        return dbService.updateEquipment(equipment);
    }

    public List<Equipment> getAvailableEquipment(int roomId) {
        return getEquipmentByRoomId(roomId).stream()
                .filter(Equipment::isAvailable)
                .toList();
    }

    public boolean reportEquipmentIssue(int equipmentId) {
        Equipment equipment = getEquipmentById(equipmentId);
        if (equipment != null) {
            equipment.setCondition("NEEDS_REPAIR");
            equipment.setAvailable(false);
            return dbService.updateEquipment(equipment);
        }
        return false;
    }

    public Equipment getEquipmentById(int id) {
        // This would require adding a method to DatabaseService
        return null;
    }
}