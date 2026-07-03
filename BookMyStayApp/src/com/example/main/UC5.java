package com.example.main;

public class UC5 {
    public static void main(String[] args) {

        Reservation reservation =
                new Reservation("R101", "Maria");

        ServiceManagement serviceManager =
                new ServiceManagement();

        serviceManager.addService(
                reservation.getReservationId(),
                new Service("Breakfast", 500));

        serviceManager.addService(
                reservation.getReservationId(),
                new Service("Airport Pickup", 1200));

        serviceManager.addService(
                reservation.getReservationId(),
                new Service("Spa", 2500));

        serviceManager.displayServices(
                reservation.getReservationId());

        System.out.println("\nTotal Service Cost : ₹"
                + serviceManager.calculateServiceCost(
                reservation.getReservationId()));
    }
}
