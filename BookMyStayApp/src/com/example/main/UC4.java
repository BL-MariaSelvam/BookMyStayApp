package com.example.main;

public class UC4 {
    public static void main(String[] args) {

        InventoryService inventory =
                new InventoryService();

        inventory.addRoomType("Single", 2);
        inventory.addRoomType("Double", 1);

        BookingQueueService queue =
                new BookingQueueService();

        queue.addRequest(new Reservation(
                101,
                "Maria",
                "Single",
                2));

        queue.addRequest(new Reservation(
                102,
                "John",
                "Single",
                1));

        queue.addRequest(new Reservation(
                103,
                "David",
                "Double",
                3));

        BookingService booking =
                new BookingService(inventory);

        while (!queue.isEmpty()) {

            Reservation reservation =
                    queue.getNextRequest();

            booking.confirmReservation(reservation);
        }

        booking.displayAllocatedRooms();

        inventory.displayInventory();
    }
}
