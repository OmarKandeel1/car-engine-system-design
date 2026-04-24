package engine;

public class ElectricEngine implements Engine {
    private int speed;

    @Override
    public void increase() {
        ++speed; // I don't know if i shold iimit the engine speeed to 200 or not, but i will not do it for now //TODO: maybe add it later
    }

    @Override
    public void decrease() {
        if(speed > 0) --speed;

    }

    @Override
    public void start() {
        speed = 0;
    }

    @Override
    public void stop() {
        speed = 0;
    }

    @Override
    public void runTimeSpeedChange(int speed_) {
        this.speed = speed_;
        System.out.println("Electric engine speed changed to " + speed_);
    }

    public String getType() {
        return "Electric Engine";
    }
}
