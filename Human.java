package ecosystem;

import java.util.List;

/**
 * Human extends Animal — can eat plants and animals and has smart behavior.
 */
public class Human extends Animal {

    private final int PLANT_ENERGY_GAIN = 5;
    private final int ANIMAL_ENERGY_GAIN = 10;

    public Human(String name, int energy) {
        super(name, energy);
    }

    @Override
    public void eat(Entity target, World world) throws SimulationException {
        if (target == null) {
            throw new SimulationException(getName() + " tried to eat a null target.");
        }

        if (target instanceof Plant) {
            increaseEnergy(PLANT_ENERGY_GAIN);
            System.out.println(getName() + " eats " + target.getName() + " (plant) and gains energy.");
            world.requestRemoval(target);

        } else if (target instanceof Animal) {
            increaseEnergy(ANIMAL_ENERGY_GAIN);
            System.out.println(getName() + " hunts " + target.getName() + " (animal) and gains energy.");
            world.requestRemoval(target);

        } else {
            throw new SimulationException(getName() + " cannot eat " + target.getName());
        }
    }

    @Override
    public void liveCycle(World world) {
        try {
            if (getEnergy() < 5) {
                // Human searches for food when energy is low
                Entity food = findFood(world);
                if (food != null) {
                    eat(food, world);
                } else {
                    move(world);
                    decreaseEnergy(1);
                    System.out.println(getName() + " searched but found no food. Energy: " + getEnergy());
                }
            } else {
                // Normal behavior: walk around and explore
                move(world);
                decreaseEnergy(1);
                System.out.println(getName() + " explores. Energy: " + getEnergy());
            }
        } catch (SimulationException ex) {
            System.out.println("[Action Failed] " + ex.getMessage());
        }

        increaseAge();
    }

    /**
     * Humans intelligently find food in the world.
     * Priority: Plants first, then Animals.
     */
    private Entity findFood(World world) {
        List<Entity> snapshot = world.getEntitiesSnapshot();

        for (Entity e : snapshot) {
            if (e != this && e instanceof Plant)
                return e;
        }
        for (Entity e : snapshot) {
            if (e != this && e instanceof Animal)
                return e;
        }
        return null;
    }

    @Override
    public String toString() {
        return "🧍 " + super.toString();
    }
}
