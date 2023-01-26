import edu.agh.wfiis.solid.ConversionInputValidator;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;

public class ConversionInputValidatorTest {

    private ConversionInputValidator conversionInputValidator;

    private final static String TIME = "18:57:01";
    private final static String WRONG_TIME_FORMAT = "18:57:";
    private final static String TIME_ZONE_FROM = "PST";
    private final static String TIME_ZONE_TO = "GMT";
    private final static String UNAVAILABLE_TIMEZONE = "CET";

    @Rule
    public ExpectedException thrown = ExpectedException.none();

    @Before
    public void setUp() {
        conversionInputValidator = new ConversionInputValidator();
    }

    @Test
    public void shouldThrowExceptionWhenNumberOfArgumentsIsInvalid() {
        //given
        String [] args = new String[]{TIME, TIME_ZONE_FROM};

        //then
        thrown.expect(IllegalArgumentException.class);
        thrown.expectMessage("Please provide all 3 arguments: <time> <zone_to_be_converted> <zone_after_convertion>");

        //when
        conversionInputValidator.validate(args);
    }

    @Test
    public void shouldThrowExceptionWhenTimeIsInvalid() {
        //given
        String [] args = new String[]{WRONG_TIME_FORMAT, TIME_ZONE_FROM, TIME_ZONE_TO};

        //then
        thrown.expect(IllegalArgumentException.class);
        thrown.expectMessage("Please provide time using correct format: HH:mm:ss");

        //when
        conversionInputValidator.validate(args);
    }

    @Test
    public void shouldThrowExceptionWhenTimezoneIsUnavailable() {
        //given
        String [] args = new String[]{TIME, TIME_ZONE_FROM, UNAVAILABLE_TIMEZONE};

        //then
        thrown.expect(IllegalArgumentException.class);

        //when
        conversionInputValidator.validate(args);
    }
}
