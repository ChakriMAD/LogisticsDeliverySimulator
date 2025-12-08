package Utilities;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    private final String logFilePath;

    public Logger(String logFilePath) {
        this.logFilePath = logFilePath;
    }

    // Append a line to log file with timestamp
    public void log(String message) {
        try (FileWriter writer = new FileWriter(logFilePath, true)) {
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            writer.write("[" + timestamp + "] " + message + "\n");
        } catch (IOException e) {
            System.err.println("Logger error: " + e.getMessage());
        }
    }

    // Convenience method for logging events without timestamp
    public void raw(String message) {
        try (FileWriter writer = new FileWriter(logFilePath, true)) {
            writer.write(message + "\n");
        } catch (IOException e) {
            System.err.println("Logger error: " + e.getMessage());
        }
    }

    // FIND ALL LINES IN LOG CONTAINING A KEYWORD
    public void findInLog(String keyword) {
        System.out.println("\n=== Searching log for: \"" + keyword + "\" ===");

        try (java.io.BufferedReader br =
                     new java.io.BufferedReader(new java.io.FileReader(logFilePath))) {

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                if (line.toLowerCase().contains(keyword.toLowerCase())) {
                    System.out.println(line);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No matching entries found.");
            }

        } catch (IOException e) {
            System.err.println("Error reading log file: " + e.getMessage());
        }
    }
    // REPLAY ENTIRE LOG FILE (PRINT LINE BY LINE)

    public void replay() {
        System.out.println("\n=== LOG REPLAY START ===");

        try (java.io.BufferedReader br =
                     new java.io.BufferedReader(new java.io.FileReader(logFilePath))) {

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.err.println("Replay error: " + e.getMessage());
        }

        System.out.println("=== LOG REPLAY END ===\n");
    }
}
