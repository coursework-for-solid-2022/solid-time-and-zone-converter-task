package edu.agh.wfiis.solid;

import static org.junit.Assert.assertEquals;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.TimeZone;
import org.junit.Before;
import org.junit.Test;

public class PstTimeZoneConversionTest {

  private PstTimeZoneConversion pstTimeZoneConversion;

  @Before
  public void setUp() {
    pstTimeZoneConversion = new PstTimeZoneConversion();
  }

  @Test
  public void shouldConvertToGmt() {
    String gmtTime = "10:00:00";
    String gmtZone = "GMT";
    ZonedDateTime zonedDateTimeToBeConvertedFrom = constructZonedDateTimeFrom(gmtTime, gmtZone);
    String pstTime = "02:00:00";

    final var result = pstTimeZoneConversion.convertFrom(zonedDateTimeToBeConvertedFrom);

    assertEquals(LocalTime.parse(pstTime), result);

  }

  private ZonedDateTime constructZonedDateTimeFrom(String time, String zoneToBeConvertedFrom) {
    LocalDateTime dateTime = LocalDateTime.of(LocalDate.now(), LocalTime.parse(time));
    ZoneId currentZoneId = TimeZone.getTimeZone(zoneToBeConvertedFrom).toZoneId();
    return dateTime.atZone(currentZoneId);
  }


}
