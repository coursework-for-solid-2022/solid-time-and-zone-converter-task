import edu.agh.wfiis.solid.GMTtoPSTConversion;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalTime;

public class GMTtoPSTConversionTest {

    private GMTtoPSTConversion gmTtoPSTConversion;

    @Before
    public void setUp() {
        gmTtoPSTConversion = new GMTtoPSTConversion();
    }

    @Test
    public void shouldConvertGmtToPst() {
        //given
        String time = "18:57:01";
        String expectedTime = "10:57:01";

        //when
        String result = gmTtoPSTConversion.convert(LocalTime.parse(time));

        //then
        Assert.assertEquals(expectedTime, result);

    }
}
