package com.railease.dao;

import com.railease.model.Booking;
import com.railease.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

        public boolean addBooking(Booking booking) {
            String sql = "INSERT INTO bookings(user_id, train_id, seats_booked) VALUES(?, ?, ?)";
            String updateSeats = "UPDATE trains SET seats_available = seats_available - ? WHERE id = ? AND seats_available >= ?";
            try(Connection conn = DBConnection.getConnection()){
                conn.setAutoCommit(false); // start transaction

                // step 1: reduce seats
                try(PreparedStatement ps1 = conn.prepareStatement(updateSeats)){
                    ps1.setInt(1,booking.getSeatsBooked());
                    ps1.setInt(2,booking.getTrainId());
                    ps1.setInt(3,booking.getUserId());
                    int updated = ps1.executeUpdate();

                    if(updated == 0){
                        conn.rollback();
                        System.err.println("[BookingDAO] Not enough seats available.");
                        return false;
                    }
                }

                // Step 2: insert booking record
                try(PreparedStatement ps2 = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
                    ps2.setInt(1,booking.getUserId());
                    ps2.setInt(2,booking.getTrainId());
                    ps2.setInt(3,booking.getSeatsBooked());
                    ps2.executeUpdate();

                    try(ResultSet keys = ps2.getGeneratedKeys()){
                        if(keys.next()) booking.setId(keys.getInt(1));
                    }
                }

                conn.commit();
                return true;

            } catch (SQLException e){
                System.err.println("[BookingDAO] addBooking failed: "+e.getMessage());
                return false;
            }
        }

        public List<String> getBookingsByUser(int userId){
            List<String> bookings = new ArrayList<>();
            String sql = """
                    SELECT t.train_name, t.source, t.destination, t.travel_date, b.seats_booked
                    FROM bookings b
                    JOIN trains t on b.train_id = t.id
                    WHERE b.user_id = ?
                    ORDER BY b.booking_date DESC;
                    """;
            try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
                ps.setInt(1,userId);
                try(ResultSet rs = ps.executeQuery()){
                    while(rs.next()){
                        String record = String.format(
                          "Train: %s | %s -> %s | Date: %s | Seats: %d",
                                rs.getString("train_name"),
                                rs.getString("source"),
                                rs.getString("destination"),
                                rs.getDate("travel_date"),
                                rs.getInt("seats_booked")
                        );
                        bookings.add(record);
                    }
                }
            } catch (SQLException e) {
                System.err.println("[BookingDAO] getBookingsByUser failed: "+e.getMessage());
            }
            return bookings;
        }

    public Booking getBookingById(int bookingId, int userId) {
        String sql = "SELECT * FROM bookings WHERE id = ? AND user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookingId);
            ps.setInt(2, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Booking(
                            rs.getInt("user_id"),
                            rs.getInt("train_id"),
                            rs.getInt("seats_booked")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("[BookingDAO] getBookingById failed: " + e.getMessage());
        }
        return null;
    }

}
