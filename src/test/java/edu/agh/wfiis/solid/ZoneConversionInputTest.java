package edu.agh.wfiis.solid;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.TimeZone;
import org.junit.Test;

public class ZoneConversionInputTest {
  private static final String[] VALID_INPUT = {"12:12:12", "GMT", "PST"};
  private static final String[] INVALID_TIME_INPUT = {":12:12", "GMT", "PST"};
  private static final String[] INVALID_ZONE1_INPUT = {":12:12", "010", "PST"};
  private static final String[] INVALID_ZONE2_INPUT = {":12:12", "GMT", "010"};


  @Test
  public void shouldCreateInstanceSuccessfullyViaCreate() {
    ZoneConversionInput zoneConversionInput= ZoneConversionInput.create(VALID_INPUT);

    assertEquals(VALID_INPUT[0],
        zoneConversionInput.getZonedDateTimeToBeConverted().toLocalTime().toString());
    assertEquals(VALID_INPUT[1],
        zoneConversionInput.getZonedDateTimeToBeConverted().getZone().getId());
    assertEquals(VALID_INPUT[2], zoneConversionInput.getZoneAfterConversion());
  }

  @Test
  public void shouldCreateInstanceSuccessfullyViaConstructor() {
    final var time = VALID_INPUT[0];
    final var zoneToBeConverted = VALID_INPUT[1];
    final var zoneAfterConversion = VALID_INPUT[2];
    LocalDateTime dateTime = LocalDateTime.of(LocalDate.now(), LocalTime.parse(time));
    ZonedDateTime zonedDatetimeToBeConverted = dateTime
        .atZone(TimeZone.getTimeZone(zoneToBeConverted).toZoneId());

    ZoneConversionInput zoneConversionInput =
        new ZoneConversionInput(zonedDatetimeToBeConverted, zoneAfterConversion);

    assertEquals(zonedDatetimeToBeConverted, zoneConversionInput.getZonedDateTimeToBeConverted());
    assertEquals(zoneAfterConversion, zoneConversionInput.getZoneAfterConversion());
  }

  @Test
  public void shouldThrowWhileCreateInstanceWithInvalidTimeInput() {
    assertThrows(IllegalArgumentException.class,
        () -> ZoneConversionInput.create(INVALID_TIME_INPUT));
  }

  @Test
  public void shouldThrowWhileCreateInstanceWithInvalidZone1Input() {
    assertThrows(IllegalArgumentException.class,
        () -> ZoneConversionInput.create(INVALID_ZONE1_INPUT));
  }

  @Test
  public void shouldThrowWhileParseWithInvalidZone2Input() {
    assertThrows(IllegalArgumentException.class,
        () -> ZoneConversionInput.create(INVALID_ZONE2_INPUT));
  }
}