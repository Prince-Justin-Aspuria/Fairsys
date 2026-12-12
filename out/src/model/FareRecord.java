/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package model;

public class FareRecord {

    private int recordId;
    private String passengerName;
    private String pickup;
    private String dropoff;
    private double distance;
    private int fare;
    private String transactionDate;
    private int baseFare;
    private double minimumDistance;
    private int additionalRate;

    public FareRecord(int recordId, String passengerName, String pickup,
                      String dropoff, double distance, int fare,
                      String transactionDate, int baseFare,
                      double minimumDistance, int additionalRate) {

        this.recordId = recordId;
        this.passengerName = passengerName;
        this.pickup = pickup;
        this.dropoff = dropoff;
        this.distance = distance;
        this.fare = fare;
        this.transactionDate = transactionDate;
        this.baseFare = baseFare;
        this.minimumDistance = minimumDistance;
        this.additionalRate = additionalRate;
    }   
    public int getRecordId() {
        return recordId;
    }
    public String getPassengerName() {
        return passengerName;
    }
    public String getPickup() {
        return pickup;
    }
    public String getDropoff() {
        return dropoff;
    }
    public double getDistance() {
        return distance;
    }
    public int getFare() {
        return fare;
    }
    public String getTransactionDate() {
        return transactionDate;
    }
    public int getBaseFare() {
        return baseFare;
    }
    public double getMinimumDistance() {
        return minimumDistance;
    }
    public int getAdditionalRate() {
        return additionalRate;
    }
}

