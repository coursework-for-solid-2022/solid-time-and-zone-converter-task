import Exceptions.InvalidTimeFormat;
import Exceptions.UnknownZoneException;

import java.text.ParseException;
import java.util.*;

public class Main {
    public static void main(String[] args) throws InvalidTimeFormat, UnknownZoneException, ParseException {

        Map<String, TimeZone> zones = new HashMap<>();
        zones.put("GMT", new TimeZone("GMT", 0));
        TimeZoneConverter timeZoneConverter = new TimeZoneConverter(zones);

        try {
            System.out.println(timeZoneConverter.convert(args[0], args[1], args[2]));
        } catch (UnknownZoneException e) {
            System.out.println(e.getMessage());
            timeZoneConverter.addAvailableZone(new TimeZone("PDT", -7));
        }
        System.out.println(timeZoneConverter.convert(args[0], args[1], args[2]));
    }
}