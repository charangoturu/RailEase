package com.railease.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Train {
    private int id;
    private String trainName;
    private String source;
    private String destination;
    private LocalDate travelDate;
    private LocalTime departureTime;
    private double price;
    private int seatsAvailable;

    public Train(){ }

    public Train(String trainName, String source, String destination, LocalDate travelDate, LocalTime departureTime, double price, int seatsAvailable) {
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.travelDate = travelDate;
        this.departureTime = departureTime;
        this.price = price;
        this.seatsAvailable = seatsAvailable;

    }

    public int getId() {
        return id;
    }

    public String getTrainName() {
        return trainName;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public double getPrice() {
        return price;
    }

    public int getSeatsAvailable() {
        return seatsAvailable;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }

    public void setDepartureTime(LocalTime departureTime) {
        this.departureTime = departureTime;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setSeatsAvailable(int seatsAvailable) {
        this.seatsAvailable = seatsAvailable;
    }

    public String toString(){
        return String.format("Train[id=%d, name=%s, %s->%s, date=%s, time=%s, price=%.2f, seatsAvailable=%d]",
                id, trainName, source, destination, travelDate, departureTime, price,seatsAvailable);
    }

}
