package com.railease.service;

import com.railease.dao.BookingDAO;
import com.railease.model.Booking;

import java.util.List;

public class BookingService {

    private final BookingDAO bookingDAO = new BookingDAO();

    public boolean bookSeats(int userId, int trainId, int seats) {
        if (userId <= 0 || trainId <= 0 || seats <= 0) return false;
        Booking booking = new Booking(userId, trainId, seats);
        return bookingDAO.addBooking(booking);
    }

    public List<String> getUserBookings(int userId) {
        if(userId <= 0) return List.of();
        return bookingDAO.getBookingsByUser(userId);
    }
}
