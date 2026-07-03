package com.example.main;

public class Reservation {
    private int reservationId;
    private String guestName;
    private String roomType;
    private int nights;
    private String assignedRoomId;

    public Reservation(int reservationId,
                       String guestName,
                       String roomType,
                       int nights) {

        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.nights = nights;
    }

    public int getReservationId() {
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

    public String getAssignedRoomId() {
        return assignedRoomId;
    }

    public void setAssignedRoomId(String assignedRoomId) {
        this.assignedRoomId = assignedRoomId;
    }

    @Override
    public String toString() {

        return "Reservation ID : " + reservationId +
                "\nGuest : " + guestName +
                "\nRoom Type : " + roomType +
                "\nRoom ID : " + assignedRoomId +
                "\nNights : " + nights;
    }
}
