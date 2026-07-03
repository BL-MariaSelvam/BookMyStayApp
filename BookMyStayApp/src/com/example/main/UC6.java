package com.example.main;

public class UC6 {
    public static void main(String[] args) {

        BookingHistoryService history =
                new BookingHistoryService();

        history.addReservation(
                new Reservation(
                        "R101",
                        "Maria",
                        "Single",
                        2,
                        "Confirmed"));

        history.addReservation(
                new Reservation(
                        "R102",
                        "John",
                        "Suite",
                        3,
                        "Confirmed"));

        history.addReservation(
                new Reservation(
                        "R103",
                        "David",
                        "Double",
                        1,
                        "Confirmed"));

        history.displayBookingHistory();

        history.cancelReservation("R102");

        history.searchReservation("R102");

        history.generateReport();
    }
}
