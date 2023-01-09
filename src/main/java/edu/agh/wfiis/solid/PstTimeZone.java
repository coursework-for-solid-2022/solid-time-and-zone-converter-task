package edu.agh.wfiis.solid;

import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.TimeZone;

public class PstTimeZone implements TimeZoneConversion {
    private static final String PST = "PST";
    @Override
    public LocalTime convert(ZonedDateTime currentZonedDateTime) {
        ZoneId newZoneId =  TimeZone.getTimeZone(PST).toZoneId();
        return currentZonedDateTime.withZoneSameInstant(newZoneId).toLocalTime();
    }
}
