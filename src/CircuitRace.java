public class CircuitRace extends Race {

    protected void startLine(Track track) {
        System.out.println("Circuit race started at start line.");
    }

    protected void finishLine(Track track) {
        System.out.println("Circuit race finished at starting line (circular track).");
    }
}