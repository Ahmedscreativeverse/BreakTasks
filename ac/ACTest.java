package ac;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ACTest {

    private AC ac;

    @BeforeEach
    void setUp() {
        ac = new AC();
    }

    @Test
    void acIsOffByDefault() {
        assertTrue(ac.isOff());
    }

    @Test
    void turnOnAC_acIsOn() {
        ac.turnOnAC();
        assertFalse(ac.isOff());
    }

    @Test
    void turnOffAC_acIsOff() {
        ac.turnOnAC();
        ac.turnOffAC();
        assertTrue(ac.isOff());
    }

    @Test
    void turnOnAC_defaultTemperatureIs24() {
        ac.turnOnAC();
        assertEquals(24, ac.getTemperature());
    }

    @Test
    void acIsOff_getTemperatureReturnsMinusOne() {
        assertEquals(-1, ac.getTemperature());
    }

    @Test
    void increaseTemperature_incrementsByOne() {
        ac.turnOnAC();
        ac.increaseTemperature();
        assertEquals(25, ac.getTemperature());
    }

    @Test
    void increaseTemperature_doesNotExceed30() {
        ac.turnOnAC();
        for (int count = 0; count < 10; count++) ac.increaseTemperature();
        assertEquals(30, ac.getTemperature());
    }

    @Test
    void acIsOff_increaseTemperatureDoesNothing() {
        ac.increaseTemperature();
        assertEquals(-1, ac.getTemperature());
    }

    @Test
    void decreaseTemperature_decrementsByOne() {
        ac.turnOnAC();
        ac.decreaseTemperature();
        assertEquals(23, ac.getTemperature());
    }

    @Test
    void decreaseTemperature_doesNotGoBelowl6() {
        ac.turnOnAC();
        for (int count = 0; count < 10; count++) ac.decreaseTemperature();
        assertEquals(16, ac.getTemperature());
    }

    @Test
    void acIsOff_decreaseTemperatureDoesNothing() {
        ac.decreaseTemperature();
        assertEquals(-1, ac.getTemperature());
    }
}