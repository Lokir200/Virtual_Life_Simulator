package ecosystem;

/**
 * Abstract base class for all living entities in the world.
 */
public abstract class Entity {
    private String name;
    private int energy;
    private int age;

    public Entity(String name, int energy) {
        this.name = name;
        this.energy = Math.max(0, energy);
        this.age = 0;
    }

    public String getName() { return name; }
    public int getEnergy() { return energy; }
    public int getAge() { return age; }

    protected void increaseEnergy(int value) {
        energy = Math.max(0, energy + value);
    }

    protected void decreaseEnergy(int value) {
        energy = Math.max(0, energy - value);
    }

    protected void increaseAge() {
        age++;
    }

    /**
     * Perform one lifecycle action (one simulation day) for the entity.
     */
    public abstract void liveCycle(World world);

    @Override
    public String toString() {
        return String.format("%s [Energy: %d, Age: %d]", name, energy, age);
    }
}
