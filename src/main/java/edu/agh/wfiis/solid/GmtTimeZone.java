package edu.agh.wfiis.solid;

import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.TimeZone;

public class GmtTimeZone implements TimeZoneConversion {
    private static final String GMT = "GMT";

    @Override
    public LocalTime convert(ZonedDateTime currentZonedDateTime) {
        ZoneId newZoneId =  TimeZone.getTimeZone(GMT).toZoneId();
        return currentZonedDateTime.withZoneSameInstant(newZoneId).toLocalTime();
    }
}
