import edu.agh.wfiis.solid.PSTtoGMTConversion;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalTime;

public class PSTtoGMTConversionTest {

    private PSTtoGMTConversion psTtoGMTConversion;

    @Before
    public void setUp() {
        psTtoGMTConversion = new PSTtoGMTConversion();
    }

    @Test
    public void shouldConvertGmtToPst() {
        //given
        String time = "18:57:01";
        String expectedTime = "02:57:01";

        //when
        String result = psTtoGMTConversion.convert(LocalTime.parse(time));

        //then
        Assert.assertEquals(expectedTime, result);

    }
}
