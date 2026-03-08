public class TurboFactory {

    public static TurboBehavior createTurbo(String type){

        if(type.equalsIgnoreCase("Alpine"))
            return new AlpineTurbo();

        if(type.equalsIgnoreCase("Cummins"))
            return new CumminsTurbo();

        if(type.equalsIgnoreCase("Honeywell"))
            return new HoneywellTurbo();

        return null;
    }
}