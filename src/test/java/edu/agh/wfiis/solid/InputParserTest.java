package edu.agh.wfiis.solid;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.TimeZone;
import org.junit.Before;
import org.junit.Test;

public class InputParserTest {
  private static final String[] VALID_INPUT = {"12:12:12", "GMT", "PST"};
  private static final String[] INVALID_TIME_INPUT = {":12:12", "GMT", "PST"};
  private static final String[] INVALID_ZONE1_INPUT = {":12:12", "010", "PST"};
  private static final String[] INVALID_ZONE2_INPUT = {":12:12", "GMT", "010"};

  private InputParser inputParser;

  @Before
  public void setUp() {
    inputParser = new InputParser();
  }

  @Test
  public void shouldParseSuccessfulWithValidInput() {
    ZoneConversionInput zoneConversionInput= inputParser.parse(VALID_INPUT);
    ZonedDateTime zonedDateTime = constructFromInput(VALID_INPUT[0], VALID_INPUT[1]);
    ZoneConversionInput expectedZoneConversionInput = new ZoneConversionInput(zonedDateTime, VALID_INPUT[2]);

    assertEquals(expectedZoneConversionInput, zoneConversionInput);
  }

  @Test
  public void shouldThrowWhileParseWithInvalidTimeInput() {
    assertThrows(IllegalArgumentException.class, () -> inputParser.parse(INVALID_TIME_INPUT));
  }

  @Test
  public void shouldThrowWhileParseWithInvalidZone1Input() {
    assertThrows(IllegalArgumentException.class, () -> inputParser.parse(INVALID_ZONE1_INPUT));
  }

  @Test
  public void shouldThrowWhileParseWithInvalidZone2Input() {
    assertThrows(IllegalArgumentException.class, () -> inputParser.parse(INVALID_ZONE2_INPUT));
  }

  private ZonedDateTime constructFromInput(String time, String zoneToBeConverted) {
    LocalDateTime dateTime = LocalDateTime.of(LocalDate.now(), LocalTime.parse(time));
    ZoneId currentZoneId = TimeZone.getTimeZone(zoneToBeConverted).toZoneId();
    return dateTime.atZone(currentZoneId);
  }
}
