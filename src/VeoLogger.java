public class VeoLogger {
    private static final String DATA_FILE = "data/veo_logs.csv";

    public static void main(String[] args) {
        if (args.length == 0) {
            printUsage();
            return;
        }

        String command = args[0];

        switch (command) {
            case "log":
                System.out.println("[TODO] Logging a new trip...");
                break;
            case "total":
                System.out.println("[TODO] Calculating total spending...");
                break;
            case "routes":
                System.out.println("[TODO] Analyzing frequent routes...");
                break;
            default:
                System.out.println("Error: Invalid command '" + command + "'.");
                printUsage();
        }
    }

    private static void printUsage() {
        System.out.println("Usage:");
        System.out.println("  java -cp src VeoLogger log <cost> \"<route>\"   Log a new Veo trip");
        System.out.println("  java -cp src VeoLogger total                  Show total amount spent");
        System.out.println("  java -cp src VeoLogger routes                 Show most frequent routes");
    }
}
