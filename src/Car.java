public abstract class Car {

    protected EngineBehavior engineBehavior;
    protected TurboBehavior turboBehavior;

    public void setEngineBehavior(EngineBehavior engineBehavior) {
        this.engineBehavior = engineBehavior;
    }

    public void setTurboBehavior(TurboBehavior turboBehavior) {
        this.turboBehavior = turboBehavior;
    }

    public void start() {
        System.out.println("Car started");
    }

    public void accelerate() {
        System.out.println("Car accelerating");
        engineBehavior.useEngine();
        turboBehavior.useTurbo();
    }

    public void stop() {
        System.out.println("Car stopped");
    }

    public abstract void carInfo();
}