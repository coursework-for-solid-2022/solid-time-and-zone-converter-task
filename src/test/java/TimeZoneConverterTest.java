import edu.agh.wfiis.solid.TimeZoneConverter;
import edu.agh.wfiis.solid.ZoneConversionInput;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalTime;
import java.util.TimeZone;

public class TimeZoneConverterTest {

    private TimeZoneConverter timeZoneConverter;

    private static final String GMT = "GMT";
    private static final String PST = "PST";

    @Before
    public void setUp() {
        timeZoneConverter = new TimeZoneConverter();
    }

    @Test
    public void shouldConvertToPST() {
        //given
        String time = "18:57:01";
        String expectedTime = "10:57:01";
        TimeZone timeZoneFrom = TimeZone.getTimeZone(GMT);
        TimeZone timeZoneTo = TimeZone.getTimeZone(PST);

        ZoneConversionInput zoneConversionInput = new ZoneConversionInput(LocalTime.parse(time), timeZoneFrom, timeZoneTo);

        //when
        String result = timeZoneConverter.convert(zoneConversionInput);

        //then
        Assert.assertEquals(expectedTime, result);
    }

    @Test
    public void shouldConvertToGMT() {
        //given
        String time = "18:57:01";
        String expectedTime = "02:57:01";
        TimeZone timeZoneFrom = TimeZone.getTimeZone(PST);
        TimeZone timeZoneTo = TimeZone.getTimeZone(GMT);

        ZoneConversionInput zoneConversionInput = new ZoneConversionInput(LocalTime.parse(time), timeZoneFrom, timeZoneTo);

        //when
        String result = timeZoneConverter.convert(zoneConversionInput);

        //then
        Assert.assertEquals(expectedTime, result);
    }
}
