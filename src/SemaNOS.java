public class SemaNOS extends CarDecorator {

    public SemaNOS(Car car) {
        super(car);
    }

    public void accelerate() {
        super.accelerate();
        System.out.println("Sema NOS BOOST!");
    }
}