package ecosystem;

/**
 * Entities that can eat implement this.
 */
public interface Eatable {
    void eat(Entity target, World world) throws SimulationException;
}
