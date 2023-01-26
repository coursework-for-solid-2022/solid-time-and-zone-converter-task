package edu.agh.wfiis.solid;

public class Main {
    public static void main(String[] args) {
        ConversionInputValidator conversionInputValidator = new ConversionInputValidator();
        conversionInputValidator.validate(args);

        ConversionInputParser conversionInputParser = new ConversionInputParser();
        ZoneConversionInput zoneConversionInput = conversionInputParser.parse(args);

        TimeZoneConverter timeZoneConverter = new TimeZoneConverter();
        System.out.printf("Time to convert: %s, Timezone: %s%n", zoneConversionInput.getTime(), zoneConversionInput.getTimeZoneFrom().getID());
        System.out.printf("Converted time: %s, Timezone: %s%n", timeZoneConverter.convert(zoneConversionInput), zoneConversionInput.getTimeZoneTo().getID());
    }
}
