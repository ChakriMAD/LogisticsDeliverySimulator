package Managers;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ScenarioRunner {

    private final SimulatorEngine engine;

    public ScenarioRunner(SimulatorEngine engine) {
        this.engine = engine;
    }

    // Read scenario-run.txt and execute commands line-by-line
    public void runScript(String filePath) {
        System.out.println("\n=== Executing Scenario Script: " + filePath + " ===");

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty() || line.startsWith("#"))
                    continue; // skip comments

                System.out.println(">>> COMMAND: " + line);

                executeCommand(line);

                if (line.equalsIgnoreCase("exit")) {
                    break;
                }
            }

        } catch (IOException e) {
            System.err.println("Error reading scenario-run script: " + e.getMessage());
        }
    }

    /**
     * Handles each supported command
     */
    private void executeCommand(String cmd) {

        String[] parts = cmd.split(" ");

        switch (parts[0].toLowerCase()) {

            case "start":
                engine.start();
                break;

            case "pause":
                engine.pause();
                break;

            case "resume":
                engine.resume();
                break;

            case "stop":
                engine.stop();
                break;

            case "step":
                engine.step();
                break;

            case "speed":
                if (parts.length == 2) {
                    try {
                        int value = Integer.parseInt(parts[1]);
                        engine.setSpeed(value);
                    } catch (NumberFormatException ignored) {
                        System.out.println("Invalid speed command.");
                    }
                }
                break;

            case "status":
                printStatus();
                break;

            case "exit":
                System.out.println("Scenario execution finished.");
                break;

            default:
                System.out.println("Unknown command in scenario-run: " + cmd);
        }
    }


    // Display simulation status (vehicles + requests)

    private void printStatus() {
        System.out.println("\n=== SIMULATION STATUS ===");
        System.out.println("Tick: " + engine.getCurrentTick());
        engine.getFleetManager().printFleetStatus();
        engine.getScheduler().printPendingRequests();
        System.out.println("==========================\n");
    }
}
