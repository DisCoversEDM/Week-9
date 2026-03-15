package main;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class RallyRaceResult implements RaceResult {
    private String raceName;
    private String location;
    private Map<Driver, Integer> results;

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new HashMap<>();
    }

    @Override
    public void recordResult(Driver driver, int points) {
        this.results.put(driver, points);
        driver.addPoints(points);
    }

    @Override
    public List<Driver> getResults() {
        ArrayList<Driver> drivers = new ArrayList<Driver>(this.results.keySet());

        Collections.sort(drivers, Comparator.comparingInt((Driver d) -> getDriverPoints(d)).reversed());

        return drivers;
    }

    @Override
    public int getDriverPoints (Driver driver) {
        return results.get(driver);
    }

    public String getRaceName() {
        return this.raceName;
    }

    public String getLocation() {
        return this.location;
    }
}