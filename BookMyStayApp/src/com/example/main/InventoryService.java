package com.example.main;

import java.util.HashMap;
import java.util.Map;

public class InventoryService {

    private HashMap<String, Integer> roomInventory = new HashMap<>();

    public void addRoomType(String roomType, int count) {
        roomInventory.put(roomType, count);
    }

    public boolean isAvailable(String roomType) {

        return roomInventory.getOrDefault(roomType, 0) > 0;
    }

    public void decrementRoom(String roomType) {

        roomInventory.put(roomType,
                roomInventory.get(roomType) - 1);
    }

    public void displayInventory() {

        System.out.println("\nCurrent Inventory");

        for (String room : roomInventory.keySet()) {

            System.out.println(room + " : "
                    + roomInventory.get(room));
        }
    }
}
