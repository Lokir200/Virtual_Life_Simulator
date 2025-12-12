package ecosystem;

import java.util.Random;

/**
 * Weather class manages the environment condition for each simulation day.
 */
public class Weather {

    private String currentCondition;
    private final String[] conditions = {"Sunny", "Rainy", "Windy", "Drought"};
    private final Random rng;

    public Weather() {
        rng = new Random();
        currentCondition = conditions[rng.nextInt(conditions.length)];
    }

    /**
     * Randomly updates the weather for the new day.
     */
    public void updateWeather() {
        currentCondition = conditions[rng.nextInt(conditions.length)];
        System.out.println("🌤️ Weather changed to: " + currentCondition);
    }

    /**
     * Returns the current weather condition.
     */
    public String getCurrentCondition() {
        return currentCondition;
    }
}
