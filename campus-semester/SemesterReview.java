import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class SemesterReview {
    private static final String[] METRICS = {"weeks_completed", "grades", "energy", "money", "career", "social"};

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java SemesterReview.java towson-semester.csv");
            System.exit(2);
        }
        try {
            printReview(readMetrics(Path.of(args[0])));
        } catch (IOException | IllegalArgumentException error) {
            System.err.println("Cannot read semester data: " + error.getMessage());
            System.exit(1);
        }
    }

    static Map<String, Integer> readMetrics(Path path) throws IOException {
        var lines = Files.readAllLines(path);
        if (lines.isEmpty() || !lines.get(0).equals("metric,value")) {
            throw new IllegalArgumentException("Expected a Campus Semester CSV export.");
        }
        Map<String, Integer> metrics = new LinkedHashMap<>();
        for (String line : lines.subList(1, lines.size())) {
            if (line.isBlank()) continue;
            String[] fields = line.split(",", -1);
            if (fields.length != 2 || metrics.putIfAbsent(fields[0], Integer.parseInt(fields[1])) != null) {
                throw new IllegalArgumentException("Invalid or duplicate metric: " + line);
            }
        }
        for (String metric : METRICS) {
            Integer value = metrics.get(metric);
            int max = switch (metric) {
                case "weeks_completed" -> 7;
                case "money" -> Integer.MAX_VALUE;
                default -> 100;
            };
            if (value == null || value < 0 || value > max) {
                throw new IllegalArgumentException("Missing or invalid metric: " + metric);
            }
        }
        return metrics;
    }

    static void printReview(Map<String, Integer> stats) {
        System.out.println("Towson Campus Semester Review");
        System.out.printf("Weeks completed: %d/7%n", stats.get("weeks_completed"));
        System.out.printf("Grades: %d/100 | Career readiness: %d/100%n", stats.get("grades"), stats.get("career"));
        System.out.printf("Energy: %d/100 | Campus connections: %d/100 | Budget: $%d%n",
                stats.get("energy"), stats.get("social"), stats.get("money"));
        if (stats.get("money") < 40) System.out.println("Budget: less than one week's expenses.");
        if (stats.get("energy") < 30) System.out.println("Energy: schedule time to recharge.");
        if (stats.get("grades") < 85) System.out.println("Academic goal: build toward a score of 85.");
        if (stats.get("career") < 50) System.out.println("Career goal: pursue another campus opportunity.");
    }
}
