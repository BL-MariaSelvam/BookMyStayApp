package com.example.main;

import java.util.LinkedList;
import java.util.Queue;

public class BookingQueueService {
//    private Queue<Reservation> bookingQueue;
//
//    public BookingQueueService() {
//
//        bookingQueue = new LinkedList<>();
//    }
//
//    // Add Booking Request
//    public void addBookingRequest(Reservation reservation) {
//
//        bookingQueue.offer(reservation);
//
//        System.out.println(
//                "Booking Request Added for "
//                        + reservation.getGuestName());
//    }
//
//    // Process Next Booking
//    public void processNextBooking() {
//
//        if (bookingQueue.isEmpty()) {
//
//            System.out.println("No Booking Requests.");
//            return;
//        }
//
//        Reservation reservation = bookingQueue.poll();
//
//        System.out.println("\nProcessing Booking...");
//        System.out.println(reservation);
//    }
//
//    // Display Queue
//    public void displayQueue() {
//
//        if (bookingQueue.isEmpty()) {
//
//            System.out.println("Booking Queue Empty.");
//            return;
//        }
//
//        System.out.println("\nCurrent Booking Queue");
//
//        for (Reservation reservation : bookingQueue) {
//
//            System.out.println("------------------------");
//            System.out.println(reservation);
//        }
//    }
//
//    // Queue Size
//    public int getPendingRequests() {
//
//        return bookingQueue.size();
//    }

    private Queue<Reservation> queue = new LinkedList<>();

    public void addRequest(Reservation reservation) {

        queue.offer(reservation);

        System.out.println("Booking Request Added : "
                + reservation.getGuestName());
    }

    public Reservation getNextRequest() {

        return queue.poll();
    }

    public boolean isEmpty() {

        return queue.isEmpty();
    }

}
