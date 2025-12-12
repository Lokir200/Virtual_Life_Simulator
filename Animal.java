package ecosystem;

/**
 * Abstract animal class — mobile and can eat.
 */
public abstract class Animal extends Entity implements Movable, Eatable {

    protected final int MOVE_COST = 2; // energy cost per move

    public Animal(String name, int energy) {
        super(name, energy);
    }

    @Override
    public void move(World world) {
        decreaseEnergy(MOVE_COST);
        increaseAge();
        // Movement logic could be expanded (positioning), for simplicity energy drain only.
    }

    @Override
    public void liveCycle(World world) {
        // Default animal lifecycle: move and check survival
        move(world);
        if (getEnergy() <= 0) {
            System.out.println(getName() + " has died of exhaustion.");
        }
    }
}
