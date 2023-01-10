package test;

import main.Main;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMain() {
        assertDoesNotThrow(() -> Main.main(new String[]{"12:23:43", "GMT", "PDT"}));
    }
}