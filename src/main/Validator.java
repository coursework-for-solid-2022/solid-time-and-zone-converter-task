package main;

import main.Exceptions.InvalidTimeFormat;
import main.Exceptions.UnknownZoneException;

import java.text.MessageFormat;
import java.util.HashSet;
import java.util.Set;

public class Validator {
    private final Set<String> validZoneNames;

    public Validator(Set<String> validZones) {
        this.validZoneNames = new HashSet<>(validZones);
    }

    public void validateZone(String zoneName) throws UnknownZoneException {
        if (!validZoneNames.contains(zoneName)) {
            throw new UnknownZoneException(MessageFormat.format("Unknown zone name - {0}.", zoneName));
        }
    }

    public void validateTime(String time) throws InvalidTimeFormat {
        // Does not need to be opened for other time formats regarding requirements :)
        if (!time.matches("(0?\\d|1\\d|2[0-3]):(0?\\d|[1-5]\\d):(0?\\d|[1-5]\\d)")) {
            throw new InvalidTimeFormat(MessageFormat.format("\"{0}\" does not match HH:mm:ss format.", time));
        }
    }

    public void addValidZoneName(String zoneName) {
        this.validZoneNames.add(zoneName);
    }
}