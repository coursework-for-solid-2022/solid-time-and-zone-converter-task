package edu.agh.wfiis.solid;

import java.time.LocalTime;
import java.util.Map;

public class TimeZoneConverter {

    private static final Map<String, TimeZoneConversion> TIMEZONES = Map.of(
            "GMT", new GmtTimeZone(),
            "PST", new PstTimeZone()
    );

    public static void main(String[] args) {
        TimeZoneConverter converter = new TimeZoneConverter();
        final var result = converter.convertTimeAndZone(args);
        System.out.println("Time after conversion: " + result);
    }

    public LocalTime convertTimeAndZone(String[] args) {
        final var params = TimeZoneConverterParser.parse(args);
        final var timeZoneAfterConversion = params.getZoneAfterConversion();
        TimeZoneConverterValidator.validateTimeZoneAvailability(TIMEZONES, timeZoneAfterConversion);
        final var timezone = TIMEZONES.get(timeZoneAfterConversion);

        System.out.println("Time before conversion: " + params.getZonedDateTimeToBeConverted().toLocalTime());
        return timezone.convert(params.getZonedDateTimeToBeConverted());
    }
}
