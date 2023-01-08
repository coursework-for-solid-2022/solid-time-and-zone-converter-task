package edu.agh.wfiis.solid;

import java.time.LocalTime;
import java.util.TimeZone;

public class TimeZoneParameters {

    private LocalTime time;
    private TimeZone timeZoneFrom;
    private TimeZone timeZoneTo;

    public TimeZoneParameters(LocalTime time, TimeZone timeZoneFrom, TimeZone timeZoneTo) {
        this.time = time;
        this.timeZoneFrom = timeZoneFrom;
        this.timeZoneTo = timeZoneTo;
    }

    public LocalTime getTime() {
        return time;
    }

    public TimeZone getTimeZoneFrom() {
        return timeZoneFrom;
    }

    public TimeZone getTimeZoneTo() {
        return timeZoneTo;
    }

}
