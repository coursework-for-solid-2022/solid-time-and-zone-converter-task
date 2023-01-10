package main;

public class TimeZone {
    final String name;
    final int timeCoordinate;

    public TimeZone(String name, int timeCoordinate){
        this.name = name;
        this.timeCoordinate = timeCoordinate;
    }
    public int getHourDifference(TimeZone compared){
        return compared.timeCoordinate - this.timeCoordinate;
    }

    public String getName() {
        return name;
    }
}
