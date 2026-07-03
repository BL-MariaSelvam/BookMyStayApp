package com.example.main;

import java.util.HashMap;

public class SearchService {
    private InventoryService inventoryService;

    public SearchService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // Display Available Rooms
    public void displayAvailableRooms() {

        HashMap<String, Integer> inventory =
                inventoryService.getRoomInventory();

        HashMap<String, Double> prices =
                inventoryService.getRoomPrices();

        HashMap<String, String> amenities =
                inventoryService.getRoomAmenities();

        System.out.println("\n======= AVAILABLE ROOMS =======");

        boolean roomFound = false;

        for (String roomType : inventory.keySet()) {

            if (inventory.get(roomType) > 0) {

                roomFound = true;

                System.out.println("--------------------------");
                System.out.println("Room Type : " + roomType);
                System.out.println("Available : " + inventory.get(roomType));
                System.out.println("Price     : ₹" + prices.get(roomType));
                System.out.println("Amenities : " + amenities.get(roomType));
            }
        }

        if (!roomFound) {
            System.out.println("No Rooms Available.");
        }
    }

    // Check Availability
    public boolean isRoomAvailable(String roomType) {

        Integer count =
                inventoryService.getRoomInventory().get(roomType);

        return count != null && count > 0;
    }

    // Search Specific Room
    public void searchRoom(String roomType) {

        HashMap<String, Integer> inventory =
                inventoryService.getRoomInventory();

        HashMap<String, Double> prices =
                inventoryService.getRoomPrices();

        HashMap<String, String> amenities =
                inventoryService.getRoomAmenities();

        if (!inventory.containsKey(roomType)) {

            System.out.println("Room Type Not Found.");
            return;
        }

        System.out.println("\nRoom Details");
        System.out.println("------------------");
        System.out.println("Room Type : " + roomType);
        System.out.println("Available : " + inventory.get(roomType));
        System.out.println("Price : ₹" + prices.get(roomType));
        System.out.println("Amenities : " + amenities.get(roomType));

        if (inventory.get(roomType) == 0) {

            System.out.println("Booking Not Allowed. Room Unavailable.");

        } else {

            System.out.println("Room Available for Booking.");

        }
    }

}
