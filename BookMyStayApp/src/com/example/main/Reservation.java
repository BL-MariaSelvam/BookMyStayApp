package com.example.main;

public class Reservation {
    private String reservationId;
    private String guestName;
    private String roomType;
    private int nights;
    private String bookingStatus;

    public Reservation(String reservationId,
                       String guestName,
                       String roomType,
                       int nights,
                       String bookingStatus) {

        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.nights = nights;
        this.bookingStatus = bookingStatus;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getNights() {
        return nights;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    @Override
    public String toString() {

        return "Reservation ID : " + reservationId +
                "\nGuest Name : " + guestName +
                "\nRoom Type : " + roomType +
                "\nNights : " + nights +
                "\nStatus : " + bookingStatus;
    }
}
