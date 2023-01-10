package test;

import main.Exceptions.InvalidTimeFormat;
import main.Exceptions.UnknownZoneException;
import main.TimeStringConverter;
import main.TimeZone;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.ParseException;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class TimeStringConverterTest {

    private TimeStringConverter timeStringConverter;

    @BeforeEach
    void setUp() {
        HashMap<String, TimeZone> zonesByName = new HashMap<>();
        zonesByName.put("GMT", new TimeZone("GMT", 0));
        zonesByName.put("PDT", new TimeZone("PDT", -7));
        this.timeStringConverter = new TimeStringConverter(zonesByName);
    }

    @Test
    void testConvert() throws UnknownZoneException, InvalidTimeFormat, ParseException {
        assertEquals("05:23:34", timeStringConverter.convert("12:23:34", "GMT", "PDT"));
    }

    @Test
    void testConvertAfterAddingZone() throws UnknownZoneException, InvalidTimeFormat, ParseException {
        timeStringConverter.addAvailableZone(new TimeZone("Test", -3));
        assertEquals("09:23:34", timeStringConverter.convert("12:23:34", "GMT", "Test"));
    }
}