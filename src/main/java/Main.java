import car.Car;
import car.CarFactory;
import engine.EngineType;

public class Main {
    public static void main(String[] args) {
        CarFactory carFactory = new CarFactory();


        //8**************************************** Test case 1: Create a car with a gas engine and perform basic operations ****************************************//
        Car gasCar = carFactory.createCar(EngineType.GAS);
        System.out.println("Created a car with " + gasCar.getEngineType() + " engine.");
        gasCar.start();
        gasCar.accelerate();
        System.out.println("Current speed: " + gasCar.getSpeed() + " km/h");
        gasCar.accelerate();
        System.out.println("Current speed: " + gasCar.getSpeed() + " km/h");
        gasCar.brake();
        System.out.println("Current speed after braking: " + gasCar.getSpeed());
        gasCar.stop();
        System.out.println("Current speed after braking: " + gasCar.getSpeed());
        //*************************************************************************************************************************************************************************//

        //8**************************************** Test case 2: Create a car with an electric engine and perform basic operations ****************************************//
        Car electricCar = carFactory.createCar(EngineType.ELECTRIC);
        System.out.println("\nCreated a car with " + electricCar.getEngineType() + " engine.");
        electricCar.start();
        electricCar.accelerate();
        System.out.println("Current speed: " + electricCar.getSpeed() + " km/h");
        electricCar.accelerate();
        System.out.println("Current speed: " + electricCar.getSpeed() + " km/h");
        electricCar.brake();
        System.out.println("Current speed after braking: " + electricCar.getSpeed());
        electricCar.stop();
        System.out.println("Current speed after braking: " + electricCar.getSpeed());
        //*************************************************************************************************************************************************************************//

            //8**************************************** Test case 3: Replace the engine of a car and check if the speed is maintained ****************************************//
        System.out.println("\nReplacing the engine of the gas car with an electric engine...");
        carFactory.replaceCarEngine(gasCar, EngineType.ELECTRIC);
        System.out.println("Current engine type: " + gasCar.getEngineType());
        System.out.println("Current speed after engine replacement: " + gasCar.getSpeed() + " km/h");
        //*****************************************************************************************************************************************************************///

        //8**************************************** Test case 4: Accelerate a car to maximum speed and check if it does not exceed the limit ****************************************//
        System.out.println("\nAccelerating the electric car to maximum speed...");
        for (int i = 0; i < 10; i++) {
            electricCar.accelerate();
            System.out.println("Current speed: " + electricCar.getSpeed() + " km/h");
        }
        //**********************************************************************************************************************(((((((((((((((((((((((((((((((((((((/

        //************************************************************ TC 5: Test the Hybrid Engine ****************************************//
        System.out.println("\nCreating a car with a hybrid engine...");
        Car hybridCar = carFactory.createCar(EngineType.HYBRID);
        System.out.println("Created a car with " + hybridCar.getEngineType() + " engine.");
        hybridCar.start();
        hybridCar.accelerate();
        System.out.println("Current speed: " + hybridCar.getSpeed() + " km/h");
        hybridCar.accelerate();
        System.out.println("Current speed: " + hybridCar.getSpeed() + " km/h");
        hybridCar.brake();
        System.out.println("Current speed after braking: " + hybridCar.getSpeed());
        hybridCar.stop();
        System.out.println("Current speed after braking: " + hybridCar.getSpeed());
        //**********************************************************************************************************************(********************************************//






    }
}
