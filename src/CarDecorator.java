public abstract class CarDecorator extends Car {

    protected Car decoratedCar;

    public CarDecorator(Car car) {
        this.decoratedCar = car;
    }

    public void carInfo() {
        decoratedCar.carInfo();
    }

    public void start() {
        decoratedCar.start();
    }

    public void accelerate() {
        decoratedCar.accelerate();
    }

    public void stop() {
        decoratedCar.stop();
    }
}