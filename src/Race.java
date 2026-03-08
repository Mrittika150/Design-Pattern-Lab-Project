import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.Scanner;

public abstract class Race {

    public final void race(Car car, Track track) {

        car.carInfo();
        track.trackInfo();

        startCar(car);
        startLine(track);

        accelerateCar(car);

        Car nosCar = pitStop(car);

        applyNos(nosCar);

        finishLine(track);

        stopCar(nosCar);

        lapTime();
    }

    protected void startCar(Car car) {
        car.start();
    }

    protected void accelerateCar(Car car) {
        car.accelerate();
    }

    protected void stopCar(Car car) {
        car.stop();
    }

    protected abstract void startLine(Track track);

    protected abstract void finishLine(Track track);


    protected Car pitStop(Car car) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("\nPit Stop Available!");
        System.out.println("Choose NOS (Resonac / Sema) or type NONE:");

        String choice = scanner.nextLine();

        if(choice.equalsIgnoreCase("Resonac"))
            return new ResonacNOS(car);

        if(choice.equalsIgnoreCase("Sema"))
            return new SemaNOS(car);

        System.out.println("No NOS applied.");

        return car;
    }


    protected void applyNos(Car car) {
        System.out.println("Applying NOS boost...");
        car.accelerate();
    }


    protected void lapTime() {

        Random random = new Random();

        long millis = Math.abs(random.nextLong()) % 3600000;

        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");

        System.out.println("Lap Time: " + sdf.format(new Date(millis)));
    }
}