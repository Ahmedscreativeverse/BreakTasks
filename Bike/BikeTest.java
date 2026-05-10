package Bike;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class BikeTest {


    private Bike getBikeAtSpeed(int speed) {
        Bike bike = new Bike();
        bike.turnOn();
        bike.setSpeed(speed);
        return bike;
    }

    @Test

    void bikeShouldBeOffByDefault() {
        Bike bike = new Bike();
        assertFalse(bike.isOn());
    }

    @Test

    void bikeShouldBeOnAfterTurnOn() {
        Bike bike = new Bike();
        bike.turnOn();
        assertTrue(bike.isOn());
    }

    @Test

    void bikeShouldBeOffAfterTurnOff() {
        Bike bike = new Bike();
        bike.turnOn();
        bike.turnOff();
        assertFalse(bike.isOn());
    }

    @Test

    void speedShouldResetToZeroWhenTurnedOff() {
        Bike bike = getBikeAtSpeed(25);
        bike.turnOff();
        assertEquals(0, bike.getSpeed());
    }



    @Test

    void accelerateOnGearOne_15to16() {
        Bike bike = getBikeAtSpeed(15);
        assertEquals(1, bike.getGear());
        bike.accelerate();
        assertEquals(16, bike.getSpeed());
    }

    @Test

    void accelerateOnGearOne_0to1() {
        Bike bike = getBikeAtSpeed(0);
        assertEquals(1, bike.getGear());
        bike.accelerate();
        assertEquals(1, bike.getSpeed());
    }

    @Test

    void accelerateOnGearTwo_24to26() {
        Bike bike = getBikeAtSpeed(24);
        assertEquals(2, bike.getGear());
        bike.accelerate();
        assertEquals(26, bike.getSpeed());
    }

    @Test

    void accelerateOnGearTwo_21to23() {
        Bike bike = getBikeAtSpeed(21);
        assertEquals(2, bike.getGear());
        bike.accelerate();
        assertEquals(23, bike.getSpeed());
    }

    @Test

    void accelerateOnGearThree_35to38() {
        Bike bike = getBikeAtSpeed(35);
        assertEquals(3, bike.getGear());
        bike.accelerate();
        assertEquals(38, bike.getSpeed());
    }

    @Test

    void accelerateOnGearFour_44to48() {
        Bike bike = getBikeAtSpeed(44);
        assertEquals(4, bike.getGear());
        bike.accelerate();
        assertEquals(48, bike.getSpeed());
    }



    @Test
    void decelerateOnGearOne_15to14() {
        Bike bike = getBikeAtSpeed(15);
        assertEquals(1, bike.getGear());
        bike.decelerate();
        assertEquals(14, bike.getSpeed());
    }

    @Test

    void decelerateShouldNotGoBelowZero() {
        Bike bike = getBikeAtSpeed(0);
        bike.decelerate();
        assertEquals(0, bike.getSpeed());
    }

    @Test

    void decelerateOnGearTwo_24to22() {
        Bike bike = getBikeAtSpeed(24);
        assertEquals(2, bike.getGear());
        bike.decelerate();
        assertEquals(22, bike.getSpeed());
    }

    @Test

    void decelerateOnGearThree_35to32() {
        Bike bike = getBikeAtSpeed(35);
        assertEquals(3, bike.getGear());
        bike.decelerate();
        assertEquals(32, bike.getSpeed());
    }

    @Test

    void decelerateOnGearFour_44to40() {
        Bike bike = getBikeAtSpeed(44);
        assertEquals(4, bike.getGear());
        bike.decelerate();
        assertEquals(40, bike.getSpeed());
    }


    @Test

    void gearChanges1to2OnAcceleration() {
        Bike bike = getBikeAtSpeed(20);
        assertEquals(1, bike.getGear());
        bike.accelerate(); // speed becomes 21
        assertEquals(2, bike.getGear());
    }

    @Test

    void gearChanges2to3OnAcceleration() {
        Bike bike = getBikeAtSpeed(29);
        assertEquals(2, bike.getGear());
        bike.accelerate();
        assertEquals(3, bike.getGear());
    }

    @Test

    void gearChanges3to4OnAcceleration() {
        Bike bike = getBikeAtSpeed(38);
        assertEquals(3, bike.getGear());
        bike.accelerate();
        assertEquals(4, bike.getGear());
    }

    @Test

    void gearChanges2to1OnDeceleration() {
        Bike bike = getBikeAtSpeed(22);
        assertEquals(2, bike.getGear());
        bike.decelerate();
        assertEquals(1, bike.getGear());
    }

    @Test

    void gearChanges3to2OnDeceleration() {
        Bike bike = getBikeAtSpeed(33);
        assertEquals(3, bike.getGear());
        bike.decelerate();
        assertEquals(2, bike.getGear());
    }

    @Test

    void gearChanges4to3OnDeceleration() {
        Bike bike = getBikeAtSpeed(44);
        assertEquals(4, bike.getGear());
        bike.decelerate();
        assertEquals(3, bike.getGear());
    }


}