package edu.agh.wfiis.solid;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.TimeZone;

public class GMTtoPSTConversion implements TimeZoneConversion {

    @Override
    public String conversion(LocalTime dateToConvert) {
        dateFormat.setTimeZone(TimeZone.getTimeZone("PST"));
        return dateFormat.format(Date.from(dateToConvert
                .atDate(LocalDate.now())
                .atZone(ZoneId.of("UTC"))
                .toInstant()));
    }
}
