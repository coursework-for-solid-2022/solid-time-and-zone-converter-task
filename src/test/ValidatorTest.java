package test;

import main.Exceptions.InvalidTimeFormat;
import main.Exceptions.UnknownZoneException;
import main.Validator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;

class ValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        this.validator = new Validator(new HashSet<>());
    }

    @Test
    void testValidateZoneWhenUnknownZone() {
        assertThrows(UnknownZoneException.class, () -> validator.validateZone("GMT"));
    }

    @Test
    void testValidateZoneWhenZoneAdded() {
        validator.addValidZoneName("GMT");
        assertDoesNotThrow(() -> validator.validateZone("GMT"));
    }

    @Test
    void testValidateTime() {
        assertThrows(InvalidTimeFormat.class, () -> validator.validateTime("23:23:1232"));
        assertDoesNotThrow(() -> validator.validateTime("23:23:12"));
    }

    @Test
    void testAddValidZoneName() {
        assertThrows(UnknownZoneException.class, () -> validator.validateZone("GMT"));
        validator.addValidZoneName("GMT");
        assertDoesNotThrow(() -> validator.validateZone("GMT"));

    }
}