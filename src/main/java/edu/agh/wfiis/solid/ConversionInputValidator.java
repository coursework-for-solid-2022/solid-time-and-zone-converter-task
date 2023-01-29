package edu.agh.wfiis.solid;

import java.util.Set;
import java.util.TimeZone;

public class ConversionInputValidator {

    public ConversionInputValidator() {
    }

    public boolean isConversionInputValid(String[] conversionInput) {
        return isTimeFormatValid(conversionInput[0])
            && isTimeZoneValid(conversionInput[1])
            && isTimeZoneValid(conversionInput[2]);
    }

    private boolean isTimeFormatValid(String time) {
        return time.matches("^(((([0-1][0-9])|(2[0-3])):?[0-5][0-9]:?[0-5][0-9]+$))");
    }

    private boolean isTimeZoneValid(String timezone) {
        return Set.of(TimeZone.getAvailableIDs()).contains(timezone);
    }
}
