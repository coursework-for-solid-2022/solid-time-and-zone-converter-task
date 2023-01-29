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

public class GmtTimeZoneConversionTest {

  private GmtTimeZoneConversion gmtTimeZoneConversion;

  @Before
  public void setUp() {
    gmtTimeZoneConversion = new GmtTimeZoneConversion();
  }

  @Test
  public void shouldConvertToGmt() {
    String pstTime = "10:00:00";
    String pstZone = "PST";
    ZonedDateTime zonedDateTimeToBeConvertedFrom = constructZonedDateTimeFrom(pstTime, pstZone);
    String gmtTime = "18:00:00";

    final var result = gmtTimeZoneConversion.convertFrom(zonedDateTimeToBeConvertedFrom);

    assertEquals(LocalTime.parse(gmtTime), result);

  }

  private ZonedDateTime constructZonedDateTimeFrom(String time, String zoneToBeConvertedFrom) {
    LocalDateTime dateTime = LocalDateTime.of(LocalDate.now(), LocalTime.parse(time));
    ZoneId currentZoneId = TimeZone.getTimeZone(zoneToBeConvertedFrom).toZoneId();
    return dateTime.atZone(currentZoneId);
  }

}