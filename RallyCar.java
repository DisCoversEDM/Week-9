package main;

public abstract class RallyCar {
    protected String make;
    protected String model;
    protected int horsepower;

    public RallyCar (String make, String model, int horsepower) {
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    public String getMake () {
        return this.make;
    }

    public String getModel() {
        return this.model;
    }

    public int getHorsepower() {
        return this.horsepower;
    }

    public abstract double calculatePerformance();
}
