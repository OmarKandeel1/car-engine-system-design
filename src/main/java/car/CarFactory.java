package car;

import engine.Engine;
import engine.EngineFactory;
import engine.EngineType;

public class CarFactory {

    public Car createCar(EngineType type_)
    {
        Engine engine = EngineFactory.createEngine(type_);
        return new Car(engine);
    }

    public void replaceCarEngine(Car car, EngineType newType)
    {
        Engine newEngine = EngineFactory.createEngine(newType);
        car.replaceEngine(newEngine);
    }
}
