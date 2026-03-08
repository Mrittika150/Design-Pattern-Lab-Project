public class EngineFactory {

    public static EngineBehavior createEngine(String type){

        if(type.equalsIgnoreCase("V6"))
            return new V6Engine();

        if(type.equalsIgnoreCase("V8"))
            return new V8Engine();

        if(type.equalsIgnoreCase("V12"))
            return new V12Engine();

        return null;
    }
}