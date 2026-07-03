package com.example.main;

public class UC3 {
    public static void main(String[] args) {

        BookingQueueService bookingQueue =
                new BookingQueueService();

        bookingQueue.addBookingRequest(
                new Reservation(101,
                        "John",
                        "Single",
                        2));

        bookingQueue.addBookingRequest(
                new Reservation(102,
                        "Maria",
                        "Double",
                        3));

        bookingQueue.addBookingRequest(
                new Reservation(103,
                        "David",
                        "Suite",
                        1));

        bookingQueue.displayQueue();

        System.out.println("\nPending Requests : "
                + bookingQueue.getPendingRequests());

        bookingQueue.processNextBooking();

        bookingQueue.processNextBooking();

        bookingQueue.displayQueue();

        System.out.println("\nPending Requests : "
                + bookingQueue.getPendingRequests());
    }
}
