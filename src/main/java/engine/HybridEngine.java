package engine;

public class HybridEngine implements Engine {
    private int speed;
    private final Engine gasEngine; // To maintain the dependency inversion principle
    private final Engine electricEngine;
    private Engine currentEngine;

    //*************************** Constructor ***************************//
    public HybridEngine() {
        this.gasEngine = new GasEngine();
        this.electricEngine = new ElectricEngine();
        this.currentEngine = gasEngine; // default engine is electric because we will start with speed Zero and this is the req to start with electric
    }
    //*******************************************************************//


    //*********************** Engine interface implementation **********************//
    @Override
    public void increase() {
        currentEngine.increase();
    }

    @Override
    public void decrease() {
        currentEngine.decrease();
    }

    @Override
    public void start() {
        currentEngine.start();
    } // it will start with the electric engine due to the REQs

    @Override
    public void stop() {
        currentEngine.stop();
    }

    @Override
    public void runTimeSpeedChange(int speed_) {
        if (speed_ < 50) {
            currentEngine = electricEngine;
        } else {
            currentEngine = gasEngine;
        }
        currentEngine.runTimeSpeedChange(speed_);
        System.out.println(currentEngine.getType() + " speed changed to " + speed_); // I think i can use insted of getType() to use getClass().getSimpleName() but i will not do it for now because i think this way is more clear and more readable and on the other side i think getClass is more flexible

    }

    public String getType() {
        return "Hybrid Engine";
    }


}
