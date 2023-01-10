package main;

import main.Exceptions.InvalidTimeFormat;
import main.Exceptions.UnknownZoneException;

import java.text.ParseException;
import java.util.*;

public class Main {
    public static void main(String[] args) throws InvalidTimeFormat, UnknownZoneException, ParseException {

        Map<String, TimeZone> zonesByName = new HashMap<>();
        zonesByName.put("GMT", new TimeZone("GMT", 0));

        TimeStringConverter timeStringConverter = new TimeStringConverter(zonesByName);
        timeStringConverter.addAvailableZone(new TimeZone("PDT", -7));

        System.out.println(timeStringConverter.convert(args[0], args[1], args[2]));
    }
}