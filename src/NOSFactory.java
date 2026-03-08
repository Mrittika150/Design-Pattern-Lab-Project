public class NOSFactory {

    public static Car applyNOS(String type, Car car) {

        if(type.equalsIgnoreCase("Resonac"))
            return new ResonacNOS(car);

        if(type.equalsIgnoreCase("Sema"))
            return new SemaNOS(car);

        System.out.println("Invalid NOS choice. No NOS applied.");

        return car;
    }
}