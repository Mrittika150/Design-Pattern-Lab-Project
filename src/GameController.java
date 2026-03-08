import java.util.Scanner;

public class GameController {

    public static void startGame() {

        Scanner scanner = new Scanner(System.in);

        // PLAYER
        System.out.println("Enter Player Name:");
        Player player = Player.getInstance(scanner.nextLine());

        System.out.println("\nWelcome " + player.getName() + " to Racing In IUT!\n");


        // CAR CATEGORY
        System.out.println("Choose car category (Coupe / Roadster):");
        String category = scanner.nextLine();

        AbstractCarFactory carFactory;

        if (category.equalsIgnoreCase("Coupe")) {
            carFactory = new CoupeFactory();
            System.out.println("Available models: Toyota, Subaru");
        }
        else if (category.equalsIgnoreCase("Roadster")) {
            carFactory = new RoadsterFactory();
            System.out.println("Available models: Porsche, Ferrari");
        }
        else {
            System.out.println("Invalid category. Defaulting to Coupe.");
            carFactory = new CoupeFactory();
            System.out.println("Available models: Toyota, Subaru");
        }


        // CAR MODEL
        System.out.println("Choose car model:");
        String model = scanner.nextLine();

        Car car = carFactory.createCar(model);

        if (car == null) {
            System.out.println("Invalid model. Defaulting to Toyota.");
            car = carFactory.createCar("Toyota");
        }


        // ENGINE
        System.out.println("\nChoose Engine (V6 / V8 / V12):");
        String engineChoice = scanner.nextLine();

        EngineBehavior engine = EngineFactory.createEngine(engineChoice);

        if (engine == null) {
            System.out.println("Invalid engine. Defaulting to V6.");
            engine = EngineFactory.createEngine("V6");
        }

        car.setEngineBehavior(engine);


        // TURBO
        System.out.println("\nChoose Turbo (Alpine / Cummins / Honeywell):");
        String turboChoice = scanner.nextLine();

        TurboBehavior turbo = TurboFactory.createTurbo(turboChoice);

        if (turbo == null) {
            System.out.println("Invalid turbo. Defaulting to Alpine.");
            turbo = TurboFactory.createTurbo("Alpine");
        }

        car.setTurboBehavior(turbo);


        // TRACK
        System.out.println("\nChoose Track (Blue / BB / Spa):");
        String trackChoice = scanner.nextLine();

        Track track = TrackFactory.createTrack(trackChoice);

        if (track == null) {
            System.out.println("Invalid track. Defaulting to Blue Moon Bay.");
            track = TrackFactory.createTrack("Blue");
        }


        // RACE TYPE
        System.out.println("\nChoose Race Type (Sprint / Circuit):");
        String raceChoice = scanner.nextLine();

        Race race = RaceFactory.createRace(raceChoice);

        if (race == null) {
            System.out.println("Invalid race type. Defaulting to Sprint.");
            race = RaceFactory.createRace("Sprint");
        }


        // START RACE
        System.out.println("\n--- RACE STARTING ---\n");

        race.race(car, track);

        System.out.println("\n--- RACE FINISHED ---");
    }
}