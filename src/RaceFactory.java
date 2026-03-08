public class RaceFactory {

    public static Race createRace(String type){

        if(type.equalsIgnoreCase("Sprint"))
            return new SprintRace();

        if(type.equalsIgnoreCase("Circuit"))
            return new CircuitRace();

        return null;
    }
}