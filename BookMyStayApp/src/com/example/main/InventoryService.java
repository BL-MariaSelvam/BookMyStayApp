package com.example.main;

import java.util.HashMap;
import java.util.Map;

public class InventoryService {

    private HashMap<String, Integer> roomInventory;
    private HashMap<String, Double> roomPrices;

    public InventoryService() {
        roomInventory = new HashMap<>();
        roomPrices = new HashMap<>();
    }

    // Add Room Type
    public void addRoomType(String roomType, int count, double price) {

        roomInventory.put(roomType, count);
        roomPrices.put(roomType, price);

        System.out.println(roomType + " Room Added Successfully.");
    }

    // Update Room Count
    public void updateRoomCount(String roomType, int count) {

        if(roomInventory.containsKey(roomType)) {

            roomInventory.put(roomType, count);
            System.out.println("Inventory Updated.");

        } else {

            System.out.println("Room Type Not Found.");

        }

    }

    // Update Price
    public void updateRoomPrice(String roomType, double price) {

        if(roomPrices.containsKey(roomType)) {

            roomPrices.put(roomType, price);
            System.out.println("Price Updated.");

        } else {

            System.out.println("Room Type Not Found.");

        }

    }

    // Check Availability
    public int getAvailableRooms(String roomType) {

        return roomInventory.getOrDefault(roomType, 0);

    }

    // Get Price
    public double getRoomPrice(String roomType) {

        return roomPrices.getOrDefault(roomType, 0.0);

    }

    // Display Inventory
    public void displayInventory() {

        System.out.println("\n========= HOTEL INVENTORY =========");

        for(String roomType : roomInventory.keySet()) {

            System.out.println("----------------------------");
            System.out.println("Room Type : " + roomType);
            System.out.println("Available : " + roomInventory.get(roomType));
            System.out.println("Price     : ₹" + roomPrices.get(roomType));
        }

        System.out.println("----------------------------------");

    }

}
