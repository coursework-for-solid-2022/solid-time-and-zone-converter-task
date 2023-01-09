package edu.agh.wfiis.solid;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

public class TimeZoneConverterValidator {

    private TimeZoneConverterValidator() {
    }


    public static void validateTimeZoneAvailability(Map<String, TimeZoneConversion> timezones,
                                              String timeZoneAfterConversion) {
        if (!timezones.containsKey(timeZoneAfterConversion)) {
            throw new IllegalArgumentException(timeZoneAfterConversion + " timezone is not supported");
        }
    }

    public static boolean isParametersValid(String[] parameters) {
        if (parameters.length != 3) {
            return false;
        }
        return isTimeFormatValid(parameters[0])
                && isTimeZoneValid(parameters[1])
                && isTimeZoneValid(parameters[2]);
    }

    private static boolean isTimeFormatValid(String time) {
        try {
            LocalTime.parse(time);
        } catch (DateTimeParseException e) {
            return false;
        }
        return true;
    }

    public static boolean isTimeZoneValid(String timezone) {
        return Set.of(TimeZone.getAvailableIDs()).contains(timezone);
    }
}
