package edu.agh.wfiis.solid;

public class Main {
    public static void main(String[] args) {
        ArgumentValidator argumentValidator = new ArgumentValidator();
        argumentValidator.validate(args);

        ArgumentParser argumentParser = new ArgumentParser();
        TimeZoneParameters timeZoneParameters = argumentParser.parse(args);

        TimeZoneConverter timeZoneConverter = new TimeZoneConverter();
        System.out.printf("Time to convert: %s, Timezone: %s%n", timeZoneParameters.getTime(), timeZoneParameters.getTimeZoneFrom().getID());
        System.out.printf("Converted time: %s, Timezone: %s%n", timeZoneConverter.convert(timeZoneParameters), timeZoneParameters.getTimeZoneTo().getID());
    }
}
