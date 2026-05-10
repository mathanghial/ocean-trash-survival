package app;

public class StationComparison {

    private String name;
    private double average;
    private double change;
    private double difference;

    public StationComparison(String name, double average, double change, double difference) {
        this.name = name;
        this.average = average;
        this.change = change;
        this.difference = difference;
    }

    public String getName() {
        return name;
    }
    public double getAverage() {
        return average;
    }
    public double getChange() {
        return change;
    }
    public double getDifference() {
        return difference;
    }

    public void setChange(double n) {
         change = n;
    }
    public void setDifference(double n) {
        difference  = n;
    }
}