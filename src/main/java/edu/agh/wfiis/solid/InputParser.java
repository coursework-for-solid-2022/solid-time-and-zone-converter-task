package edu.agh.wfiis.solid;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.TimeZone;

public class InputParser {
    public InputParser() {}

    public ZoneConversionInput parse(String[] args) {
        final var conversionInputValidator = new ConversionInputValidator();
        if(!conversionInputValidator.isConversionInputValid(args)){
            throw new IllegalArgumentException("Passed arguments are not valid!" +
                " Please follow the format: <HH:mm:ss> <zone_to_be_converted> <zone_after_conversion>");
        }
        final var zonedDatetimeToBeConvertedFrom = parseFromTimeAndZone(args[0], args[1]);
        final var zoneToBeConvertedTo =  args[2];
        return new ZoneConversionInput(zonedDatetimeToBeConvertedFrom, zoneToBeConvertedTo);
    }

    private ZonedDateTime parseFromTimeAndZone(String time, String zoneToBeConvertedFrom) {
        LocalDateTime dateTime = LocalDateTime.of(LocalDate.now(), LocalTime.parse(time));
        ZoneId currentZoneId = TimeZone.getTimeZone(zoneToBeConvertedFrom).toZoneId();
        return dateTime.atZone(currentZoneId);
    }
}
