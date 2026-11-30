import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Project Veo-Logger
 *
 * This program contains implementation for veo-logging in a terminal
 * where the user can log in veo trips and get a total and frequency in route usage.
 * the program gives instructions on how to run it, and gives output depending on 
 * what command the user types in 
 *
 * @author Jayesh Attri
 * @version Nov 29, 2026
 */

public class VeoLogger {
    private static final String DATA_FILE = "data/veo_logs.csv";

    public static void main(String[] args) {
        if (args.length == 0) {
            printUsage(); 
            return;
        }

        String command = args[0];
        
        // Catching the commands the user might type out and running them
        switch (command) {
            case "log":
                logTrip(args);
                break;
            case "total":
                showTotal();
                break;
            case "routes":
                showRoutes();
                break;
            default:
                System.out.println("Error: Invalid command '" + command + "'.");
                printUsage();
        }
    }
    
    // Implementation for Logging Trips
    private static void logTrip(String[] args) {
        if (args.length < 3) {
            System.out.println("Error: Missing arguments for log.");
            System.out.println("Usage: java -cp src VeoLogger log <cost> \"<route>\"");
            return;
        }

        double cost;
        try {
            cost = Double.parseDouble(args[1]);
            if (cost < 0 || Double.isNaN(cost) || Double.isInfinite(cost)) {
                System.out.println("Error: Cost must be a valid positive number.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Cost must be a valid number (e.g., 3.50).");
            return;
        }

        // Combines arguments in case the user forgot quotes around the route
        String route = "";
        for (int i = 2; i < args.length; i++) {
            route += args[i];
            if (i < args.length - 1) {
                route += " ";
            }
        }
        
        // Replace commas so route names don't break CSV column parsing later
        route = route.replace(",", " ").trim();
        
        if (route.isEmpty()) {
            System.out.println("Error: Route cannot be blank.");
            return;
        }

        // Checks if the input is in "<Start> to <End>" format 
        int toIndex = route.toLowerCase().indexOf(" to ");
        if (toIndex == -1) {
            System.out.println("Error: Route must follow the format \"<Start> to <End>\" (e.g., \"WALC to Corec\").");
            return;
        }
            
        // take in only the start and end of the route
        String start = route.substring(0, toIndex).trim().toUpperCase();
        String end = route.substring(toIndex + 4).trim().toUpperCase();

        if (start.isEmpty() || end.isEmpty()) {
            System.out.println("Error: Both a start and end location are required (e.g., \"WALC to Corec\").");
            return;
        }

        route = start + " to " + end;
        
        // sets the data of what time the user types in the log
        String date = LocalDate.now().toString();
        File file = new File(DATA_FILE);

        // Ensure the data/ directory exists on a fresh clone before writing
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }

        try (PrintWriter out = new PrintWriter(new FileWriter(file, true))) {
            out.printf("%s,%.2f,%s%n", date, cost, route);
            System.out.printf("Logged trip: %s | $%.2f | %s%n", date, cost, route);
        } catch (IOException e) {
            System.out.println("Error writing to " + DATA_FILE + ": " + e.getMessage());
        }
    }
    
    
    // implementation to count the total amount that the user has spent on Veo Trips
    private static void showTotal() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("No trips logged yet. Total spent: $0.00");
            return;
        }

        double total = 0.0;
        int tripCount = 0;
        
        // Reads through the CSV file 
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                
                // Split by comma so it is easier to access the cost column
                String[] parts = line.split(",");
                if (parts.length < 3) {
                    continue;
                }

                try {
                    total += Double.parseDouble(parts[1]);
                    tripCount++;
                } catch (NumberFormatException e) {
                    // Skips the corrupted lines
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading " + DATA_FILE + ": " + e.getMessage());
            return;
        }

        System.out.printf("Total spent: $%.2f across %d trip(s)%n", total, tripCount);
    }
    
    // implementation for frequent routes 
    private static void showRoutes() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("No trips logged yet.");
            return;
        }
        
        // String is the route and Integer is the number of times that route has been used
        HashMap<String, Integer> routeCounts = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length < 3) {
                    continue;
                }

                String route = parts[2].trim();
                if (!route.isEmpty()) {
                    int currentCount = routeCounts.getOrDefault(route, 0);
                    routeCounts.put(route, currentCount + 1);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading " + DATA_FILE + ": " + e.getMessage());
            return;
        }

        if (routeCounts.isEmpty()) {
            System.out.println("No routes logged yet.");
            return;
        }

        // Put all unique route names in a list and sort them by count (highest first)
        ArrayList<String> sortedRoutes = new ArrayList<>(routeCounts.keySet());
        sortedRoutes.sort((a, b) -> routeCounts.get(b) - routeCounts.get(a));

        System.out.println("Most Frequent Routes:");
        for (int i = 0; i < sortedRoutes.size(); i++) {
            String route = sortedRoutes.get(i);
            int count = routeCounts.get(route);
            String label;
            if (count == 1) {
                label = "trip";
            } else {
                label = "trips";
            }
            System.out.printf("%d. %s (%d %s)%n", i + 1, route, count, label);
        }
    }
    
    // Usage guide for the program
    private static void printUsage() {
        System.out.println("Usage:");
        System.out.println("  java -cp src VeoLogger log <cost> \"<route>\"   Log a new Veo trip");
        System.out.println("  java -cp src VeoLogger total                  Show total amount spent");
        System.out.println("  java -cp src VeoLogger routes                 Show most frequent routes");
    }
}

