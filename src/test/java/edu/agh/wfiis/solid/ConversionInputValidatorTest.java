package edu.agh.wfiis.solid;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;


public class ConversionInputValidatorTest {

  private static final String[] VALID_INPUT = {"12:12:12", "GMT", "PST"};
  private static final String[] INVALID_TIME_INPUT = {":12:12", "GMT", "PST"};
  private static final String[] INVALID_ZONE1_INPUT = {":12:12", "010", "PST"};
  private static final String[] INVALID_ZONE2_INPUT = {":12:12", "GMT", "010"};

  private ConversionInputValidator conversionInputValidator;

  @Before
  public void setUp() {
    conversionInputValidator = new ConversionInputValidator();
  }
  @Test
  public void shouldBeTrueIfConversionInputValid(){
    assertTrue(conversionInputValidator.isConversionInputValid(VALID_INPUT));
  }

  @Test
  public void shouldBeFalseIfWrongTimeFormat(){
    assertFalse(conversionInputValidator.isConversionInputValid(INVALID_TIME_INPUT));
  }

  @Test
  public void shouldBeFalseIfTimeZone1Invalid(){
    assertFalse(conversionInputValidator.isConversionInputValid(INVALID_ZONE1_INPUT));
  }

  @Test
  public void shouldBeFalseIfTimeZone2Invalid(){
    assertFalse(conversionInputValidator.isConversionInputValid(INVALID_ZONE2_INPUT));
  }
}
