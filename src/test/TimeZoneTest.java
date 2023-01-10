package test;

import main.TimeZone;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TimeZoneTest {
    private TimeZone timeZoneGMT;
    private TimeZone timeZonePDT;

    @BeforeEach
    void setUp() {
        this.timeZoneGMT = new TimeZone("GMT", 0);
        this.timeZonePDT = new TimeZone("PDT", -7);
    }

    @Test
    void testGetHourDifference() {
        assertEquals(timeZoneGMT.getHourDifference(timeZonePDT), -7);
    }

    @Test
    void testGetName() {
        assertEquals("GMT", this.timeZoneGMT.getName());
        assertEquals("PDT", this.timeZonePDT.getName());
    }
}