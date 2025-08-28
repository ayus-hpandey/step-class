import java.util.*;

public class CSVAnalyzer {

    // Parse CSV into 2D array
    public static String[][] parseCSV(String input) {
        List<String[]> rows = new ArrayList<>();
        int start = 0;
        List<String> fields = new ArrayList<>();

        for (int i = 0; i <= input.length(); i++) {
            if (i == input.length() || input.charAt(i) == ',' || input.charAt(i) == '\n') {
                String field = input.substring(start, i).trim();
                fields.add(field);
                start = i + 1;

                if (i == input.length() || input.charAt(i) == '\n') {
                    rows.add(fields.toArray(new String[0]));
                    fields.clear();
                }
            }
        }
        return rows.toArray(new String[0][0]);
    }

    // Validate numeric field using ASCII
    public static boolean isNumeric(String s) {
        if (s.length() == 0) return false;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch < '0' || ch > '9') return false;
        }
        return true;
    }

    // Analyze data (min, max, avg for numeric columns)
    public static void analyzeData(String[][] data) {
        int cols = data[0].length;

        System.out.println("\n--- Data Analysis Report ---");
        for (int c = 0; c < cols; c++) {
            boolean numeric = true;
            for (int r = 1; r < data.length; r++) {
                if (!isNumeric(data[r][c]) && !data[r][c].isEmpty()) {
                    numeric = false;
                    break;
                }
            }

            if (numeric) {
                int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE, sum = 0, count = 0;
                for (int r = 1; r < data.length; r++) {
                    if (isNumeric(data[r][c])) {
                        int val = Integer.parseInt(data[r][c]);
                        min = Math.min(min, val);
                        max = Math.max(max, val);
                        sum += val;
                        count++;
                    }
                }
                double avg = (count > 0) ? (double) sum / count : 0;
                System.out.printf("Column '%s' -> Min: %d, Max: %d, Avg: %.2f\n",
                        data[0][c], min, max, avg);
            } else {
                Set<String> unique = new HashSet<>();
                for (int r = 1; r < data.length; r++) {
                    if (!data[r][c].isEmpty()) unique.add(data[r][c]);
                }
                System.out.printf("Column '%s' -> Unique values: %d\n", data[0][c], unique.size());
            }
        }
    }

    // Display formatted table
    public static void displayTable(String[][] data) {
        int cols = data[0].length;
        int[] widths = new int[cols];

        // Find max width per column
        for (int c = 0; c < cols; c++) {
            int maxW = 0;
            for (int r = 0; r < data.length; r++) {
                if (data[r][c].length() > maxW) maxW = data[r][c].length();
            }
            widths[c] = maxW + 2;
        }

        // Print table
        System.out.println("\n--- Formatted Table ---");
        for (int r = 0; r < data.length; r++) {
            for (int c = 0; c < cols; c++) {
                String val = data[r][c];
                if (val.isEmpty()) val = "[MISSING]";
                System.out.printf("%-" + widths[c] + "s", val);
            }
            System.out.println();
        }
    }

    // Main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter CSV-like data (end input with an empty line):");
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = sc.nextLine();
            if (line.isEmpty()) break;
            sb.append(line).append("\n");
        }

        String[][] data = parseCSV(sb.toString());

        // Display formatted table
        displayTable(data);

        // Analyze data
        analyzeData(data);
    }
}
