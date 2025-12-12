package ecosystem;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages running lifecycle for each entity and removing dead ones.
 */
public class LifeCycleManager {

    /**
     * Execute one lifecycle step for every entity.
     * @param entities live entity list (snapshot safe)
     * @param world reference to world for interactions
     * @throws SimulationException on critical conditions
     */
    public void runCycle(List<Entity> entities, World world) throws SimulationException {

        // Safety check: prevent world from crashing due to too many entities
        if (entities.size() > 1000) {
            throw new SimulationException("Overpopulation detected: " + entities.size() + " entities.");
        }

        // Work on a snapshot to avoid ConcurrentModificationException
        List<Entity> snapshot = new ArrayList<>(entities);

        for (Entity e : snapshot) {
            e.liveCycle(world);
        }
    }

    /**
     * Removes entities that are dead or marked for removal
     */
    public void removeDeadAndRequested(List<Entity> entities, World world) {

        // Remove entities with zero or negative energy
        entities.removeIf(e -> e.getEnergy() <= 0);

        // Remove entities requested by the world (e.g., eaten)
        List<Entity> toRemove = world.consumeRemovalRequests();

        if (!toRemove.isEmpty()) {
            entities.removeAll(toRemove);
        }
    }
}
