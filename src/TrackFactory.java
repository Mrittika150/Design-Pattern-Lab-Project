public class TrackFactory {

    public static Track createTrack(String type) {

        if(type.equalsIgnoreCase("Blue"))
            return new BlueMoonBay();

        if(type.equalsIgnoreCase("BB"))
            return new BBRaceway();

        if(type.equalsIgnoreCase("Spa"))
            return new SpaFrancorchamps();

        return null;
    }
}