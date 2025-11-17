package com.railease.service;

import com.railease.model.Train;
import com.railease.dao.TrainDAO;
import com.railease.model.User;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;


public class TrainService {
    private final TrainDAO trainDAO = new TrainDAO();

    public boolean addTrain(Train t){
        // basic validations (MNC style): not null, seats >=0, price >=0
        if(t == null || t.getTrainName() == null || t.getSource() == null || t.getDestination() == null) return false;
        if(t.getSeatsAvailable() < 0 || t.getPrice() < 0) return false;
        return trainDAO.addTrain(t);
    }

    public List<Train> getAllTrains(){
        return trainDAO.listAllTrains();
    }

    public List<Train> searchTrains(String source, String destination){
        if(source == null || destination == null) return List.of();
        return trainDAO.searchTrains(source.trim(), destination.trim());
    }

    public boolean deleteTrain(int id){
        return trainDAO.deleteTrain(id);
    }


}
