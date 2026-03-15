package main;

public class Driver {
    private String name;
    private String country;
    private int points;
    private RallyCar car;
    private static int totalPoints = 0;

    public Driver (String name, String country, RallyCar car) {
        this.name = name;
        this.country = country;
        this.points = 0;
        this.car = car;
    }

    public String getName () {
        return this.name;
    }

    public String getCountry () {
        return this.country;
    }

    public void addPoints (int points) {
        this.points += points;
        totalPoints += points;
    }

    public int getPoints () {
        return this.points;
    }

    public RallyCar getCar () {
        return this.car;
    }

    public void setCar (RallyCar newCar) {
        this.car = newCar;
    }

    public static int getTotalPoints () {
        return totalPoints;
    }
}
