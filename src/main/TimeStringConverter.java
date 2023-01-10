package main;

import main.Exceptions.InvalidTimeFormat;
import main.Exceptions.UnknownZoneException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Map;

public class TimeStringConverter {

    private final Validator inputValidator;
    private final Map<String, TimeZone> availableZones;

    public TimeStringConverter(Map<String, TimeZone> availableZones) {
        this.inputValidator = new Validator(availableZones.keySet());
        this.availableZones = availableZones;
    }

    private void validateInput(String time, String sourceZone, String goalZone) throws UnknownZoneException,
            InvalidTimeFormat {
        this.inputValidator.validateZone(sourceZone);
        this.inputValidator.validateZone(goalZone);
        this.inputValidator.validateTime(time);
    }
    
    public String convert(String time, String sourceZoneName, String targetZoneName) throws UnknownZoneException,
            InvalidTimeFormat, ParseException {

        validateInput(time, sourceZoneName, targetZoneName);

        TimeZone sourceZone = this.availableZones.get(sourceZoneName);
        TimeZone targetZone = this.availableZones.get(targetZoneName);

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new SimpleDateFormat("HH:mm:ss").parse(time));
        calendar.add(Calendar.HOUR_OF_DAY, sourceZone.getHourDifference(targetZone));
        return new SimpleDateFormat("HH:mm:ss").format(calendar.getTime());
    }

    public void addAvailableZone(TimeZone addedTimeZone) {
        availableZones.put(addedTimeZone.getName(), addedTimeZone);
        inputValidator.addValidZoneName(addedTimeZone.getName());
    }
}
