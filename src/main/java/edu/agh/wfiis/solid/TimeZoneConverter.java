package edu.agh.wfiis.solid;

import java.time.LocalTime;
import java.util.Map;

public class TimeZoneConverter {

    private static final Map<String, ConvertableTimeZone> CONVERSIONS_BY_ZONE_NAME = Map.of(
            "GMT", new GmtTimeZoneConversion(),
            "PST", new PstTimeZoneConversion()
    );

    public static void main(String[] args) {
        try {
            TimeZoneConverter converter = new TimeZoneConverter();
            final var result = converter.convert(args);
            System.out.println("Time after conversion: " + result);
        }
        catch (IllegalArgumentException argumentException) {
            System.out.println(argumentException.getMessage());
        }
        catch (Exception exception) {
            System.out.println("Unexpected error occurred");
        }
    }

    public LocalTime convert(String[] args) {
        if (!isInputSizeValid(args)) {
            throw new IllegalArgumentException(
                "Input length is not valid. Please follow the format:"
                    + " <HH:mm:ss> <zone_to_be_converted> <zone_after_conversion>");
        }
        final var zoneConversionInput = constructZoneConversionInput(args);
        return convertTimeAndZone(zoneConversionInput);
    }

    private boolean isInputSizeValid(String[] args) {
        return args.length == 3;
    }

    private ZoneConversionInput constructZoneConversionInput(String[] args) {
        final var conversionInputValidator = new ConversionInputValidator();
        if(!conversionInputValidator.isConversionInputValid(args)){
            throw new IllegalArgumentException("Passed arguments are not valid!" +
                " Please follow the format: <HH:mm:ss> <zone_to_be_converted> <zone_after_conversion>");
        }
        return ZoneConversionInput.create(args);
    }

    private LocalTime convertTimeAndZone(ZoneConversionInput zoneConversionInput) {
        final var timeZoneToBeConvertedTo = zoneConversionInput.getZoneAfterConversion();

        if (!isTimeZoneAvailable(timeZoneToBeConvertedTo)) {
            throw new IllegalArgumentException(timeZoneToBeConvertedTo + " timezone is not supported");
        }

        final var timezone = CONVERSIONS_BY_ZONE_NAME.get(timeZoneToBeConvertedTo);
        return timezone.convertFrom(zoneConversionInput.getZonedDateTimeToBeConverted());
    }

    private boolean isTimeZoneAvailable(String timeZoneAfterConversion) {
        return CONVERSIONS_BY_ZONE_NAME.containsKey(timeZoneAfterConversion);
    }
}
