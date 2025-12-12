package ecosystem;

/**
 * Plant - gains energy passively (photosynthesis) each cycle.
 */
public class Plant extends Entity {

    private static final int PHOTOSYNTHESIS_GAIN = 2;
    private static final int MAX_ENERGY = 20;

    public Plant(String name, int energy) {
        super(name, energy);
    }

    @Override
    public void liveCycle(World world) {
        // Plants do photosynthesis to gain energy
        increaseEnergy(PHOTOSYNTHESIS_GAIN);

        // Cap energy so plants do not grow infinitely
        if (getEnergy() > MAX_ENERGY) {
            int excess = getEnergy() - MAX_ENERGY;
            decreaseEnergy(excess);
        }

        increaseAge();
    }

    @Override
    public String toString() {
        return "🌿 " + super.toString();
    }
}
