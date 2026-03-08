public class ResonacNOS extends CarDecorator {

    public ResonacNOS(Car car) {
        super(car);
    }

    public void accelerate() {
        super.accelerate();
        System.out.println("Resonac NOS BOOST!");
    }
}