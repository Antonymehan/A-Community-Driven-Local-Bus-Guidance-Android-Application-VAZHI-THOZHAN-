package com.vazhithozhan;

public class BusResult {

    private String busName;
    private String departureTime;
    private String arrivalTime;
    private String duration;
    private String days;
    private String busType;
    private String from;
    private String to;

    // ✅ Constructor with 8 parameters
    public BusResult(String busName, String departureTime, String arrivalTime,
                     String duration, String days, String busType,
                     String from, String to) {

        this.busName = busName;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.duration = duration;
        this.days = days;
        this.busType = busType;
        this.from = from;
        this.to = to;
    }

    // ✅ Getters (MATCHING YOUR ADAPTER)
    public String getBusName() {
        return busName;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public String getDuration() {
        return duration;
    }

    public String getDays() {
        return days;
    }

    public String getBusType() {
        return busType;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }
}