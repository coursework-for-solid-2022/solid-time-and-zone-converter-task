import edu.agh.wfiis.solid.ConversionInputParser;
import edu.agh.wfiis.solid.ZoneConversionInput;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalTime;
import java.util.TimeZone;

public class ConversionInputParserTest {

    private ConversionInputParser conversionInputParser;

    @Before
    public void setUp() {
        conversionInputParser = new ConversionInputParser();
    }

    @Test
    public void shouldParseInput() {
        //given
        String time = "18:57:01";
        String timeZoneFrom = "PST";
        String timeZoneTo = "GMT";
        String [] args = new String[]{time, timeZoneFrom, timeZoneTo};

        //when
        ZoneConversionInput zoneConversionInput = conversionInputParser.parse(args);

        //then
        Assert.assertEquals(LocalTime.parse(time), zoneConversionInput.getTime());
        Assert.assertEquals(TimeZone.getTimeZone(timeZoneFrom), zoneConversionInput.getTimeZoneFrom());
        Assert.assertEquals(TimeZone.getTimeZone(timeZoneTo), zoneConversionInput.getTimeZoneTo());
    }

}
