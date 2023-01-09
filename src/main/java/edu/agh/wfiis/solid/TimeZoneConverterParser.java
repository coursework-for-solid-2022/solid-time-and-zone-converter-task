package edu.agh.wfiis.solid;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.TimeZone;

public class TimeZoneConverterParser {
    private TimeZoneConverterParser() {}

    public static TimeZoneConverterParameters parse(String[] args) {
        if(!TimeZoneConverterValidator.isParametersValid(args)) {
            throw new IllegalArgumentException("Passed arguments are not valid!" +
                    " Please follow the format: <HH:mm:ss> <zone_to_be_converted> <zone_after_conversion>");
        }
        final var zonedDatetimeToBeConverted =parseToZonedDateTimeToBeConverted(args[0], args[1]);
        return new TimeZoneConverterParameters(zonedDatetimeToBeConverted, args[2]);
    }

    private static ZonedDateTime parseToZonedDateTimeToBeConverted(String time, String zoneToBeConverted) {
        LocalDateTime dateTime = LocalDateTime.of(LocalDate.now(), LocalTime.parse(time));
        ZoneId currentZoneId = TimeZone.getTimeZone(zoneToBeConverted).toZoneId();
        return dateTime.atZone(currentZoneId);
    }
}
