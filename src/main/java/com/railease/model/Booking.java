package com.railease.model;

import java.time.LocalDateTime;

public class Booking {
    private int id;
    private int userId;
    private int trainId;
    private int seatsBooked;
    private LocalDateTime bookingDate;

    public Booking(){ }

    public Booking(int userId, int trainId, int seatsBooked){
        this.userId = userId;
        this.trainId = trainId;
        this.seatsBooked = seatsBooked;
        this.bookingDate = LocalDateTime.now();
    }


    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTrainId() {
        return trainId;
    }

    public void setTrainId(int trainId) {
        this.trainId = trainId;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public void setSeatsBooked(int seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }

    @Override
    public String toString() {
        return String.format("Booking[id=%d, userId=%d, trainId=%d, seats=%d, date=%s]", id, userId, trainId, seatsBooked, bookingDate);
    }
}
