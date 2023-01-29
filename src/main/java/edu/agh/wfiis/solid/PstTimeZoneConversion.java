package edu.agh.wfiis.solid;

import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.TimeZone;

public class PstTimeZoneConversion implements ConvertableTimeZone {
    private static final String ZONE_TO_BE_CONVERTED_TO = "PST";
    @Override
    public LocalTime convertFrom(ZonedDateTime currentZonedDateTime) {
        ZoneId newZoneId =  TimeZone.getTimeZone(ZONE_TO_BE_CONVERTED_TO).toZoneId();
        return currentZonedDateTime.withZoneSameInstant(newZoneId).toLocalTime();
    }
}
