package edu.agh.wfiis.solid;

import java.time.ZonedDateTime;
import java.util.Objects;

public class ZoneConversionInput {

    private final ZonedDateTime zonedDateTimeToBeConverted;
    private final String zoneAfterConversion;

  static public ZoneConversionInput create(String[] parameters) {
    final var inputValidator = new ConversionInputValidator();
    if(!inputValidator.isConversionInputValid(parameters)){
      throw new IllegalArgumentException("Passed arguments are not valid!" +
          " Please follow the format: <HH:mm:ss> <zone_to_be_converted> <zone_after_conversion>");
    }

    final var inputParser = new InputParser();
    return inputParser.parse(parameters);
  }

    public ZoneConversionInput(ZonedDateTime zonedDateTimeToBeConverted, String zoneAfter) {
        this.zonedDateTimeToBeConverted = zonedDateTimeToBeConverted;
        this.zoneAfterConversion = zoneAfter;

    }

    public ZonedDateTime getZonedDateTimeToBeConverted() {
        return zonedDateTimeToBeConverted;
    }

    public String getZoneAfterConversion() {
        return zoneAfterConversion;
    }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ZoneConversionInput that = (ZoneConversionInput) o;
    return Objects.equals(zonedDateTimeToBeConverted, that.zonedDateTimeToBeConverted)
        && Objects.equals(zoneAfterConversion, that.zoneAfterConversion);
  }

  @Override
  public int hashCode() {
    return Objects.hash(zonedDateTimeToBeConverted, zoneAfterConversion);
  }
}
