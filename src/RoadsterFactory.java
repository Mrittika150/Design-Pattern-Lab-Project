public class RoadsterFactory implements AbstractCarFactory {

    public Car createCar(String type) {

        if(type.equalsIgnoreCase("Porsche"))
            return new PorscheBoxster();

        if(type.equalsIgnoreCase("Ferrari"))
            return new Ferrari812();

        return null;
    }
}