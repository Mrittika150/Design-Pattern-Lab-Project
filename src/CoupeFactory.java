public class CoupeFactory implements AbstractCarFactory {

    public Car createCar(String type) {

        if(type.equalsIgnoreCase("Toyota"))
            return new ToyotaGR86();

        if(type.equalsIgnoreCase("Subaru"))
            return new SubaruBRZ();

        return null;
    }
}