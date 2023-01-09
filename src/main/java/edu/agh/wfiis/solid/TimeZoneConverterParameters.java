package edu.agh.wfiis.solid;

import java.time.ZonedDateTime;

public class TimeZoneConverterParameters {

    private final ZonedDateTime zonedDateTimeToBeConverted;
    private final String zoneAfterConversion;

    public TimeZoneConverterParameters(ZonedDateTime zonedDateTimeToBeConverted, String zoneAfter) {
        this.zonedDateTimeToBeConverted = zonedDateTimeToBeConverted;
        this.zoneAfterConversion = zoneAfter;

    }

    public ZonedDateTime getZonedDateTimeToBeConverted() {
        return zonedDateTimeToBeConverted;
    }

    public String getZoneAfterConversion() {
        return zoneAfterConversion;
    }

}
