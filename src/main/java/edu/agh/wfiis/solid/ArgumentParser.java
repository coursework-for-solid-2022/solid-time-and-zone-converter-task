package edu.agh.wfiis.solid;


import java.time.LocalTime;
import java.util.TimeZone;

public class ArgumentParser {
    public TimeZoneParameters parse(String... args) {
        String time = args[0];
        TimeZone timeZoneFrom = TimeZone.getTimeZone(args[1]);
        TimeZone timeZoneTo = TimeZone.getTimeZone(args[2]);
        return new TimeZoneParameters(LocalTime.parse(time), timeZoneFrom, timeZoneTo);
    }
}
