package car;

import engine.Engine;

public class Car {

    private Engine engine;
    private int speed;

    public Car(Engine engine_) {
        this.engine = engine_;
        this.speed = 0;
    }

    public void start() {
        engine.start();
        speed = 0;
    }

    public void stop() {
        engine.stop();
        speed = 0;
    }
    public void accelerate() {
        if (speed < 200) {
            speed += 20;
          //  engine.increase(); // I will not use this method because it is not clear how much it should increase the speed, so i will just change the speed directly and call the runTimeSpeedChange method to update the engine speed
            engine.runTimeSpeedChange(speed);
        }
    }

    public void brake() {
        if (speed > 0) {
            speed -= 20;
          //  engine.decrease();
            engine.runTimeSpeedChange(speed);
        }
    }

    public void replaceEngine(Engine newEngine) {
        this.engine = newEngine;
        this.engine.runTimeSpeedChange(speed);
    }

    public int getSpeed() {
        return speed;
    }

    public String getEngineType() {
        return engine.getType();
    }


}
