package ecosystem;

/**
 * Application-specific exception for simulation faults.
 * Used to handle invalid behaviors or world conditions.
 */
public class SimulationException extends Exception {

    public SimulationException(String message) {
        super(message);
    }
}
