package com.example.main;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class BookingService {
    private InventoryService inventoryService;

    // Prevent duplicate room IDs
    private Set<String> bookedRoomIds = new HashSet<>();

    // Room Type -> Assigned Room IDs
    private HashMap<String, Set<String>> allocatedRooms =
            new HashMap<>();

    public BookingService(InventoryService inventoryService) {

        this.inventoryService = inventoryService;
    }

    public void confirmReservation(Reservation reservation) {

        String roomType = reservation.getRoomType();

        if (!inventoryService.isAvailable(roomType)) {

            System.out.println("No " + roomType +
                    " Rooms Available.");

            return;
        }

        int roomNumber = 1;

        String roomId;

        do {

            roomId = roomType.substring(0,1).toUpperCase()
                    + String.format("%03d", roomNumber);

            roomNumber++;

        } while (bookedRoomIds.contains(roomId));

        bookedRoomIds.add(roomId);

        allocatedRooms
                .computeIfAbsent(roomType,
                        k -> new HashSet<>())
                .add(roomId);

        reservation.setAssignedRoomId(roomId);

        inventoryService.decrementRoom(roomType);

        System.out.println("\nReservation Confirmed");
        System.out.println(reservation);
    }

    public void displayAllocatedRooms() {

        System.out.println("\nAllocated Rooms");

        for (String roomType : allocatedRooms.keySet()) {

            System.out.println(roomType + " -> "
                    + allocatedRooms.get(roomType));
        }
    }
}
