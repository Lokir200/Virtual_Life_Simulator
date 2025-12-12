package ecosystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * World is the central environment that holds all entities,
 * weather conditions, and manages lifecycle execution.
 */
public class World {

    private final List<Entity> entities;
    private final Weather weather;
    private final LifeCycleManager manager;

    // Temporary list used when entities request to remove others (e.g., eaten)
    private final List<Entity> removalRequests;

    public World() {
        this.entities = new ArrayList<>();
        this.weather = new Weather();
        this.manager = new LifeCycleManager();
        this.removalRequests = new ArrayList<>();
    }

    /**
     * Add a new entity to the world.
     */
    public void addEntity(Entity e) {
        if (e != null) entities.add(e);
    }

    /**
     * User-safe snapshot of all entities (read-only).
     */
    public List<Entity> getEntitiesSnapshot() {
        return Collections.unmodifiableList(new ArrayList<>(entities));
    }

    /**
     * Called by Human or other entities when something is eaten.
     */
    public void requestRemoval(Entity e) {
        if (e != null) removalRequests.add(e);
    }

    /**
     * Consume removal requests in one atomic batch.
     */
    public List<Entity> consumeRemovalRequests() {
        List<Entity> copy = new ArrayList<>(removalRequests);
        removalRequests.clear();
        return copy;
    }

    /**
     * One day of simulation in the world.
     */
    public void simulate() throws SimulationException {
        // Step 1: Update weather
        weather.updateWeather();

        // Step 2: Run lifecycle for each entity
        manager.runCycle(entities, this);

        // Step 3: Remove dead or eaten entities
        manager.removeDeadAndRequested(entities, this);
    }

    /**
     * Print the current status of the world:
     * Weather + all living entities.
     */
    public void printStatus() {
        System.out.println("----- 🌎 World Status -----");
        System.out.println("Current Weather: " + weather.getCurrentCondition());

        if (entities.isEmpty()) {
            System.out.println("[No living entities remain]");
        } else {
            for (Entity e : entities) {
                System.out.println(e);
            }
        }

        System.out.println("---------------------------\n");
    }
}
