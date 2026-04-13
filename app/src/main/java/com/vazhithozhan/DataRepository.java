package com.vazhithozhan;

import java.util.ArrayList;
import java.util.List;

/**
 * Mock data repository. Replace with real API / database in production.
 */
public class DataRepository {

    private static DataRepository instance;
    private final List<SavedRoute> savedRoutes = new ArrayList<>();
    private final List<BusResult> allBuses = new ArrayList<>();

    private DataRepository() {
        // Seed saved routes
        savedRoutes.add(new SavedRoute("KrishnanKovil", "Srivilliputhur", "GOVERNMENT"));
        savedRoutes.add(new SavedRoute("Rajapalayam",   "KrishnanKovil",  "GOVERNMENT"));
        savedRoutes.add(new SavedRoute("Thulukkapatti", "Srivilliputhur", "PRIVATE"));
        savedRoutes.add(new SavedRoute("Koomapatti",    "Sivakasi",       "PRIVATE"));

        // Seed comprehensive mock data
        // GOVERNMENT BUSES
        allBuses.add(new BusResult("Kayser Weekly Bus", "9:24 AM", "9:50 AM", "0h25m", "All Days", "GOVERNMENT", "KrishnanKovil", "Srivilliputhur"));
        allBuses.add(new BusResult("AKV Govt Express", "12:00 PM", "1:00 PM", "1h0m", "S M T W T F S", "GOVERNMENT", "KrishnanKovil", "Srivilliputhur"));
        allBuses.add(new BusResult("Srivi Lions", "9:24 AM", "9:50 AM", "0h25m", "S M T W T F S", "GOVERNMENT", "KrishnanKovil", "Srivilliputhur"));
        
        allBuses.add(new BusResult("Tamil Nadu State", "7:00 AM", "7:30 AM", "0h30m", "All Days", "GOVERNMENT", "Rajapalayam", "KrishnanKovil"));
        allBuses.add(new BusResult("District Express", "2:30 PM", "3:10 PM", "0h40m", "S M T W T F S", "GOVERNMENT", "Rajapalayam", "KrishnanKovil"));

        allBuses.add(new BusResult("Madurai Fast", "6:00 AM", "8:30 AM", "2h30m", "All Days", "GOVERNMENT", "Srivilliputhur", "Madurai"));
        allBuses.add(new BusResult("Theni Express", "10:00 AM", "1:00 PM", "3h0m", "All Days", "GOVERNMENT", "Srivilliputhur", "Theni"));

        // PRIVATE BUSES
        allBuses.add(new BusResult("AKV Private Bus", "12:00 PM", "1:00 PM", "1h0m", "S M T W T F S", "PRIVATE", "Thulukkapatti", "Srivilliputhur"));
        allBuses.add(new BusResult("Srivi Lions", "9:24 AM", "9:50 AM", "0h25m", "S M T W T F S", "PRIVATE", "Thulukkapatti", "Srivilliputhur"));
        
        allBuses.add(new BusResult("Kayser Weekly", "8:00 AM", "8:30 AM", "0h30m", "All Days", "PRIVATE", "Koomapatti", "Sivakasi"));
        allBuses.add(new BusResult("Royal Travels", "5:00 PM", "5:45 PM", "0h45m", "S M T W T F S", "PRIVATE", "Koomapatti", "Sivakasi"));
        
        allBuses.add(new BusResult("SRT Connect", "9:00 AM", "10:30 AM", "1h30m", "All Days", "PRIVATE", "Sivakasi", "Virudhunagar"));
        allBuses.add(new BusResult("City Rider", "11:00 AM", "12:00 PM", "1h0m", "S M T W T F S", "PRIVATE", "Sivakasi", "Virudhunagar"));
    }

    public static DataRepository getInstance() {
        if (instance == null) instance = new DataRepository();
        return instance;
    }

    public List<SavedRoute> getSavedRoutes() {
        return new ArrayList<>(savedRoutes);
    }

    public void addSavedRoute(SavedRoute route) {
        savedRoutes.add(route);
    }

    /**
     * Returns mock bus results filtered by from, to, and type.
     */
    public List<BusResult> searchBuses(String from, String to, String busType) {
        List<BusResult> results = new ArrayList<>();
        for (BusResult bus : allBuses) {
            if (bus.getBusType().equalsIgnoreCase(busType) &&
                bus.getFrom().equalsIgnoreCase(from) &&
                bus.getTo().equalsIgnoreCase(to)) {
                results.add(bus);
                return results;
            }
        }
        return results;
    }
}
