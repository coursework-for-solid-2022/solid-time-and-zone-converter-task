package edu.agh.wfiis.solid;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.TimeZone;

public class PSTtoGMTConversion implements TimeZoneConversion {

    @Override
    public String conversion(LocalTime dateToConvert) {
        dateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return dateFormat.format(Date.from(dateToConvert
                .atDate(LocalDate.now())
                .atZone(ZoneId.of(ZoneId.SHORT_IDS.get("PST")))
                .toInstant()));
    }
}
