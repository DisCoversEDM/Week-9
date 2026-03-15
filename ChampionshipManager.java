package main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ChampionshipManager {

    private ArrayList<Driver> drivers;
    private ArrayList<RallyRaceResult> raceResults;

    private static ChampionshipManager instance;

    private ChampionshipManager () {
        this.drivers = new ArrayList<Driver>();
        this.raceResults = new ArrayList<RallyRaceResult>();
    }

    public static ChampionshipManager getInstance () {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver (Driver driver) {
        this.drivers.add(driver);
    }

    public void addRaceResult (RallyRaceResult raceResult) {
        this.raceResults.add(raceResult);
    }

    public ArrayList<RallyRaceResult> getRaceResults() {
        return this.raceResults;
    }

    public static Driver getLeadingDriver() {
        ChampionshipManager manager = getInstance();

        if (manager.drivers.isEmpty()) {
            return null;
        }

        Driver leader = manager.drivers.get(0);

        for (Driver driver : manager.drivers) {
            if (driver.getPoints() > leader.getPoints()) {
                leader = driver;
            }
        }

        return leader;
    }

    public static int getTotalChampionshipPoints() {
        int totalPoints = 0;
        for (Driver driver : ChampionshipManager.getDriverStandings()) {
            totalPoints += driver.getPoints();
        }

        return totalPoints;
    }

    public static ArrayList<Driver> getDriverStandings() {
        ArrayList<Driver> standings = new ArrayList<>(instance.drivers);

        Collections.sort(standings, Comparator.comparingInt(Driver::getPoints).reversed());

        return standings;
    }

}
