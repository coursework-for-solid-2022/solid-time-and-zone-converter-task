package edu.agh.wfiis.solid;

import java.util.Map;

public class TimeZoneConverter {

    private final Map<String, TimeZoneConversion> timeZoneConversions = Map.of(
        "PST", new GMTtoPSTConversion(),
        "GMT", new PSTtoGMTConversion()
    );

    public String convert(TimeZoneParameters timeZoneParameters) {
        return timeZoneConversions.get(timeZoneParameters.getTimeZoneTo().getID()).conversion(timeZoneParameters.getTime());
    }
}
