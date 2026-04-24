
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.*;
import car.Car;
import car.CarFactory;
import engine.EngineType;

// I could added same test for the rest of Cars but i only added this to show how to test cars using TestNG

public class GasCarTests {

    private Car gasCar;
    private CarFactory carFactory;

    @BeforeMethod
    public void setUp() {
        carFactory = new CarFactory();
        gasCar = carFactory.createCar(EngineType.GAS);
    }

    @Test
    public void testCarCreation() {
        assertNotNull(gasCar);
        assertEquals(gasCar.getSpeed(), 0);
        assertEquals(gasCar.getEngineType(), "Gas Engine");
    }

    @Test
    public void testStart() {
        gasCar.start();
        assertEquals(gasCar.getSpeed(), 0);
    }

    @Test
    public void testStop() {
        gasCar.accelerate();
        gasCar.stop();
        assertEquals(gasCar.getSpeed(), 0);
    }

    @Test
    public void testAccelerate() {
        gasCar.start();
        gasCar.accelerate();
        assertEquals(gasCar.getSpeed(), 20);
        gasCar.accelerate();
        assertEquals(gasCar.getSpeed(), 40);
    }

    @Test
    public void testBrake() {
        gasCar.start();
        gasCar.accelerate();
        gasCar.accelerate();
        gasCar.brake();
        assertEquals(gasCar.getSpeed(), 20);
        gasCar.brake();
        assertEquals(gasCar.getSpeed(), 0);
        gasCar.brake(); // should not go below 0
        assertEquals(gasCar.getSpeed(), 0);
    }

    @Test
    public void testMaxSpeed() {
        gasCar.start();
        for (int i = 0; i < 10; i++) {
            gasCar.accelerate();
        }
        assertEquals(gasCar.getSpeed(), 200);
        gasCar.accelerate(); // should not exceed 200
        assertEquals(gasCar.getSpeed(), 200);
    }
}
