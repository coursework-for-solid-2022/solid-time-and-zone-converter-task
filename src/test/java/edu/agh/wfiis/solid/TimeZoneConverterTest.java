package edu.agh.wfiis.solid;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import java.time.LocalTime;
import org.junit.Before;
import org.junit.Test;

public class TimeZoneConverterTest {

  private static final String VALID_TIME = "12:12:12";
  private static final String[] VALID_INPUT_GMT_TO_PST = {VALID_TIME, "GMT", "PST"};
  private static final String[] VALID_INPUT_PST_TO_GMT = {VALID_TIME, "PST", "GMT"};
  private static final String[] INVALID_TIME_INPUT = {":12:12", "GMT", "PST"};
  private static final String[] INVALID_ZONE1_INPUT = {VALID_TIME, "010", "PST"};
  private static final String[] INVALID_ZONE2_INPUT = {VALID_TIME, "GMT", "010"};
  private static final String[] INVALID_INPUT_SIZE = {VALID_TIME, "GMT"};

  private TimeZoneConverter timeZoneConverter;

  @Before
  public void setUp() {
    timeZoneConverter = new TimeZoneConverter();
  }

  @Test
  public void shouldBeConvertedFromGmtToPstSuccessfully() {
    final var expectedTime = LocalTime.parse(VALID_TIME).minusHours(8);
    final var result = timeZoneConverter.convert(VALID_INPUT_GMT_TO_PST);

    assertEquals(expectedTime, result);
  }

  @Test
  public void shouldBeConvertedFromPstToGmtSuccessfully() {
    final var expectedTime = LocalTime.parse(VALID_TIME).plusHours(8);
    final var result = timeZoneConverter.convert(VALID_INPUT_PST_TO_GMT);

    assertEquals(expectedTime, result);
  }

  @Test
  public void shouldThrowIfInvalidTimeInput() {
    assertThrows(IllegalArgumentException.class,
        () -> timeZoneConverter.convert(INVALID_TIME_INPUT));
  }

  @Test
  public void shouldThrowIfInvalidZone1Input() {
    assertThrows(IllegalArgumentException.class,
        () -> timeZoneConverter.convert(INVALID_ZONE1_INPUT));
  }

  @Test
  public void shouldThrowIfInvalidZone2Input() {
    assertThrows(IllegalArgumentException.class,
        () -> timeZoneConverter.convert(INVALID_ZONE2_INPUT));
  }

  @Test
  public void shouldThrowIfInvalidSizeInput() {
    assertThrows(IllegalArgumentException.class,
        () -> timeZoneConverter.convert(INVALID_INPUT_SIZE));
  }
}