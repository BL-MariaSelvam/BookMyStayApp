package com.example.main;

import java.util.HashMap;
import java.util.Map;

public class InventoryService {

    private HashMap<String, Integer> roomInventory;
    private HashMap<String, Double> roomPrices;
    private HashMap<String, String> roomAmenities;

    public InventoryService() {

        roomInventory = new HashMap<>();
        roomPrices = new HashMap<>();
        roomAmenities = new HashMap<>();
    }

    public void addRoom(String roomType,
                        int count,
                        double price,
                        String amenities) {

        roomInventory.put(roomType, count);
        roomPrices.put(roomType, price);
        roomAmenities.put(roomType, amenities);
    }

    public HashMap<String, Integer> getRoomInventory() {
        return roomInventory;
    }

    public HashMap<String, Double> getRoomPrices() {
        return roomPrices;
    }

    public HashMap<String, String> getRoomAmenities() {
        return roomAmenities;
    }

}
