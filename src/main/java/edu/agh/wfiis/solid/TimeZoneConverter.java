package edu.agh.wfiis.solid;

import java.util.Map;

public class TimeZoneConverter {

    private final Map<String, TimeZoneConversion> timeZoneConversions = Map.of(
        "PST", new GMTtoPSTConversion(),
        "GMT", new PSTtoGMTConversion()
    );

    public String convert(ZoneConversionInput zoneConversionInput) {
        return timeZoneConversions.get(zoneConversionInput.getTimeZoneTo().getID()).convert(zoneConversionInput.getTime());
    }
}
