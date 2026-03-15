package main;

import java.util.HashMap;
import java.util.Map;

public class ChampionshipStatistics {
    public static double calculateAveragePointsPerDriver() {
        return (double) ChampionshipManager.getTotalChampionshipPoints() / ChampionshipManager.getDriverStandings().size();
    }

    public static String findMostSuccessfulCountry() {
        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver d : ChampionshipManager.getDriverStandings()) {
            String country = d.getCountry();
            int points = d.getPoints();

            countryPoints.put(country, countryPoints.getOrDefault(country, 0) + points);
        }

        String bestCountry = "";
        int maxPoints = 0;

        for (Map.Entry<String, Integer> entry : countryPoints.entrySet()) {
            if (entry.getValue() > maxPoints) {
                maxPoints = entry.getValue();
                bestCountry = entry.getKey();
            }
        }

        return bestCountry;
    }

    public static int getTotalRacesHeld() {
        ChampionshipManager manager = ChampionshipManager.getInstance();
        return manager.getRaceResults().size();
    }
}
