package edu.agh.wfiis.solid;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;

public class ConversionInputValidator {
    private List<String> availableTimezones = Arrays.asList("GMT", "PST");

    public void validate(String... args) {
        checkNumberOfArguments(args);
        checkTime(args);
        checkTimeZones(args);
    }

    private void checkNumberOfArguments(String... args) {
        if (args.length != 3) {
            throw new IllegalArgumentException("Please provide all 3 arguments: <time> <zone_to_be_converted> <zone_after_convertion>");
        }
    }

    private void checkTime(String... args) {
        try {
            LocalTime.parse(args[0]);
        } catch (DateTimeParseException e) {
            throw  new IllegalArgumentException("Please provide time using correct format: HH:mm:ss");
        }
    }

    private void checkTimeZones(String... args) {
        if (!availableTimezones.contains(args[1]) || !availableTimezones.contains(args[2])) {
            throw new IllegalArgumentException("Wrong time zone. Supported timezones: " + availableTimezones);
        }
    }
}
