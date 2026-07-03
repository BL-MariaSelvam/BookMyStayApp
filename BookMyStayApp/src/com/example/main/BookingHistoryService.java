package com.example.main;

import java.util.ArrayList;
import java.util.List;

public class BookingHistoryService {
    // Stores all confirmed reservations
    private List<Reservation> bookingHistory;

    public BookingHistoryService() {
        bookingHistory = new ArrayList<>();
    }

    // Add Confirmed Reservation
    public void addReservation(Reservation reservation) {

        bookingHistory.add(reservation);

        System.out.println("Reservation Added Successfully.");
    }

    // Display Booking History
    public void displayBookingHistory() {

        if (bookingHistory.isEmpty()) {

            System.out.println("No Booking History Available.");
            return;
        }

        System.out.println("\n========== BOOKING HISTORY ==========");

        for (Reservation reservation : bookingHistory) {

            System.out.println("--------------------------------");
            System.out.println(reservation);
        }
    }

    // Cancel Reservation
    public void cancelReservation(String reservationId) {

        for (Reservation reservation : bookingHistory) {

            if (reservation.getReservationId()
                    .equalsIgnoreCase(reservationId)) {

                reservation.setBookingStatus("Cancelled");

                System.out.println("Reservation "
                        + reservationId
                        + " Cancelled Successfully.");

                return;
            }
        }

        System.out.println("Reservation Not Found.");
    }

    // Search Reservation
    public void searchReservation(String reservationId) {

        for (Reservation reservation : bookingHistory) {

            if (reservation.getReservationId()
                    .equalsIgnoreCase(reservationId)) {

                System.out.println("\nReservation Found");
                System.out.println("----------------------");
                System.out.println(reservation);

                return;
            }
        }

        System.out.println("Reservation Not Found.");
    }

    // Generate Report
    public void generateReport() {

        int confirmed = 0;
        int cancelled = 0;

        for (Reservation reservation : bookingHistory) {

            if (reservation.getBookingStatus()
                    .equalsIgnoreCase("Confirmed")) {

                confirmed++;

            } else if (reservation.getBookingStatus()
                    .equalsIgnoreCase("Cancelled")) {

                cancelled++;
            }
        }

        System.out.println("\n========= BOOKING REPORT =========");
        System.out.println("Total Reservations : "
                + bookingHistory.size());

        System.out.println("Confirmed Bookings : "
                + confirmed);

        System.out.println("Cancelled Bookings : "
                + cancelled);
    }
}
