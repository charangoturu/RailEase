package com.railease.dao;

import com.railease.model.Train;
import com.railease.util.DBConnection;

import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class TrainDAO {

    public boolean addTrain(Train train){
        String sql = "insert into trains (train_name, source, destination, travel_date, departure_time, price, seats_Available) values (?, ?, ?, ?, ?, ?, ?)";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            ps.setString(1,train.getTrainName());
            ps.setString(2,train.getSource());
            ps.setString(3,train.getDestination());
            ps.setDate(4,java.sql.Date.valueOf(train.getTravelDate()));
            ps.setTime(5, java.sql.Time.valueOf(train.getDepartureTime()));
            ps.setDouble(6,train.getPrice());
            ps.setInt(7,train.getSeatsAvailable());

            int rows = ps.executeUpdate();
            if(rows > 0){
                try(ResultSet keys = ps.getGeneratedKeys()){
                    if(keys.next()){
                        train.setId(keys.getInt(1));
                    }
                }
                return true;
            }
        }catch (SQLException e){
            System.err.println("[TrainDAO] addTrain failed: " + e.getMessage());
        }
        return false;
    }

    public List<Train> listAllTrains(){
        List<Train> trains = new ArrayList<>();
        String sql = "SELECT * FROM trains ORDER BY travel_date, departure_time";
        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                trains.add(mapRowToTrain(rs));
            }
        }catch (SQLException e){
            System.err.println("[TrainDAO] listAllTrains failed: " + e.getMessage());
        }
        return trains;
    }

    public List<Train> searchTrains(String source, String destination){
        List<Train> trains = new ArrayList<>();
        String sql = "SELECT * FROM trains WHERE LOWER(source)=? AND LOWER(destination)=? ORDER BY travel_date, departure_time";
        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1,source.toLowerCase());
            ps.setString(2,destination.toLowerCase());
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    trains.add(mapRowToTrain(rs));
                }
            }
        }catch (SQLException e){
            System.err.println("[TrainDAO] searchTrains failed: " + e.getMessage());
        }
        return trains;
    }

    public boolean deleteTrain(int id){
        String sql = "DELETE FROM trains WHERE id = ?";
        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,id);
            return ps.executeUpdate()>0;
        } catch (SQLException e){
            System.err.println("[TrainDAO] deleteTrain failed: " + e.getMessage());
            return false;
        }
    }

    private Train mapRowToTrain(ResultSet rs) throws SQLException{
        Train t = new  Train();
        t.setId(rs.getInt("id"));
        t.setTrainName(rs.getString("train_name"));
        t.setSource(rs.getString("source"));
        t.setDestination(rs.getString("destination"));
        Date d = rs.getDate("travel_date");
        t.setTravelDate(d != null ? d.toLocalDate():null);
        Time tm = rs.getTime("departure_time");
        t.setDepartureTime(tm != null ? tm.toLocalTime():null);
        t.setSeatsAvailable(rs.getInt("seats_Available"));
        return t;
    }

    public Train getTrainById(int id) {
        String sql = "SELECT * FROM trains WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRowToTrain(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("[TrainDAO] getTrainById failed: " + e.getMessage());
        }
        return null;
    }


}
