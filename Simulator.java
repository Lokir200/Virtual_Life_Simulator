package ecosystem;

import java.util.Scanner;

public class Simulator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Virtual Life Simulator ===");

        System.out.print("Enter number of days to simulate: ");
        int daysToSimulate = sc.nextInt();

        System.out.print("Enter number of Humans: ");
        int humanCount = sc.nextInt();

        System.out.print("Enter number of Plants: ");
        int plantCount = sc.nextInt();

        // Create the world
        World world = new World();

        // Add user-defined Humans
        for (int i = 1; i <= humanCount; i++) {
            world.addEntity(new Human("Human" + i, 15));
        }

        // Add user-defined Plants
        for (int i = 1; i <= plantCount; i++) {
            world.addEntity(new Plant("Plant" + i, 10));
        }

        System.out.println("\nSimulation starting...\n");

        try {
            for (int day = 1; day <= daysToSimulate; day++) {
                System.out.println("\n🌞 Day " + day + " begins!");
                world.simulate();
                world.printStatus();
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ignored) {}
            }
            System.out.println("\nSimulation complete!");
        } catch (SimulationException ex) {
            System.out.println("Simulation stopped: " + ex.getMessage());
        }

        sc.close();
    }
}
