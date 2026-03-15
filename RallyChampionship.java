package main;

import java.util.List;

public class RallyChampionship {
    public static void main( String[] args ) {
        ChampionshipManager manager = ChampionshipManager.getInstance();

        GravelCar gravelCar = new GravelCar("Gravel", "Rally", 300, 1.41);
        AsphaltCar asphaltCar = new AsphaltCar("Asphalt", "Car", 500, 0.94);
        
        Driver ogier = new Driver("Sébastien Ogier", "France", gravelCar);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", gravelCar);
        Driver tanak = new Driver("Ott Tänak", "Estonia", gravelCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", gravelCar);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult rallyFinland = new RallyRaceResult("Rally Finland", "Jyväskylä");
        rallyFinland.recordResult(ogier, 25);
        rallyFinland.recordResult(tanak, 18);
        rallyFinland.recordResult(rovanpera, 15);
        rallyFinland.recordResult(neuville, 12);

        manager.addRaceResult(rallyFinland);
        
        RallyRaceResult monteCarloRally = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        ogier.setCar(asphaltCar);
        rovanpera.setCar(asphaltCar);
        tanak.setCar(asphaltCar);
        neuville.setCar(asphaltCar);
        monteCarloRally.recordResult(rovanpera, 25);
        monteCarloRally.recordResult(neuville, 18);
        monteCarloRally.recordResult(ogier, 15);
        monteCarloRally.recordResult(tanak, 12);

        manager.addRaceResult(monteCarloRally);

        List<Driver> standings = ChampionshipManager.getDriverStandings();
        for (int i = 0; i < standings.size(); i++) {
            Driver d = standings.get(i);
            System.out.println((i+1) + ". " + d.getName() + " (" + d.getCountry() + "): " + d.getPoints() + " points");
        }

        System.out.println();
        System.out.println("===== CHAMPIONSHIP LEADER =====");
        Driver d = ChampionshipManager.getLeadingDriver();
        System.out.println(d.getName() + " with " + d.getPoints() + " points");

        System.out.println();
        System.out.println("===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " +  ChampionshipManager.getDriverStandings().size());
        System.out.println("Total Races: " + ChampionshipStatistics.getTotalRacesHeld());
        System.out.println("Average Points Per Driver: " + ChampionshipStatistics.calculateAveragePointsPerDriver());
        System.out.println("Most Successful Country: " + ChampionshipStatistics.findMostSuccessfulCountry());
        System.out.println("Total Championship Points: " + ChampionshipManager.getTotalChampionshipPoints());

        
        System.out.println();
        System.out.println("===== RACE RESULTS =====");
        System.out.println("Race: " + rallyFinland.getRaceName() + " (" + rallyFinland.getLocation() + ")");
        int i = 0;
        for (Driver driver : rallyFinland.getResults()) {
            i++;
            System.out.println("Position " + i + ": " + driver.getName() + " - " + rallyFinland.getDriverPoints(driver) + " points");
        }
        System.out.println();
        System.out.println("Race: " + monteCarloRally.getRaceName() + " (" + monteCarloRally.getLocation() + ")");
        i = 0;
        for (Driver driver : monteCarloRally.getResults()) {
            i++;
            System.out.println("Position " + i + ": " + driver.getName() + " - " + monteCarloRally.getDriverPoints(driver) + " points");
        }
        
        System.out.println();
        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: " + gravelCar.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltCar.calculatePerformance());

    }
}
