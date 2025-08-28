import java.util.*;

public class PasswordAnalyzer {

    // Analyze password and return array: {len, upper, lower, digit, special, score}
    public static int[] analyzePassword(String password) {
        int upper = 0, lower = 0, digit = 0, special = 0;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (ch >= 65 && ch <= 90) upper++;
            else if (ch >= 97 && ch <= 122) lower++;
            else if (ch >= 48 && ch <= 57) digit++;
            else special++;
        }

        int score = 0;

        // length points
        if (password.length() > 8) {
            score += (password.length() - 8) * 2;
        }

        // variety points
        if (upper > 0) score += 10;
        if (lower > 0) score += 10;
        if (digit > 0) score += 10;
        if (special > 0) score += 10;

        // penalty for common patterns
        String lowerPass = password.toLowerCase();
        if (lowerPass.contains("123") || lowerPass.contains("abc") || lowerPass.contains("qwerty")) {
            score -= 10;
        }

        return new int[]{password.length(), upper, lower, digit, special, score};
    }

    // Determine strength level
    public static String getStrength(int score) {
        if (score <= 20) return "Weak";
        else if (score <= 50) return "Medium";
        else return "Strong";
    }

    // Password generator
    public static String generatePassword(int length) {
        Random rand = new Random();
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String special = "!@#$%^&*()-_+=<>?";

        String all = upper + lower + digits + special;
        StringBuilder sb = new StringBuilder();

        // Ensure at least 1 of each
        sb.append(upper.charAt(rand.nextInt(upper.length())));
        sb.append(lower.charAt(rand.nextInt(lower.length())));
        sb.append(digits.charAt(rand.nextInt(digits.length())));
        sb.append(special.charAt(rand.nextInt(special.length())));

        // Fill remaining
        for (int i = 4; i < length; i++) {
            sb.append(all.charAt(rand.nextInt(all.length())));
        }

        // Shuffle
        List<Character> chars = new ArrayList<>();
        for (int i = 0; i < sb.length(); i++) chars.add(sb.charAt(i));
        Collections.shuffle(chars);

        StringBuilder result = new StringBuilder();
        for (char c : chars) result.append(c);

        return result.toString();
    }

    // Display results in table
    public static void displayResults(String[] passwords) {
        System.out.printf("%-15s %-6s %-6s %-6s %-6s %-8s %-8s %-10s\n",
                "Password", "Len", "Upper", "Lower", "Digit", "Special", "Score", "Strength");
        System.out.println("--------------------------------------------------------------------");

        for (String pass : passwords) {
            int[] res = analyzePassword(pass);
            String strength = getStrength(res[5]);
            System.out.printf("%-15s %-6d %-6d %-6d %-6d %-8d %-8d %-10s\n",
                    pass, res[0], res[1], res[2], res[3], res[4], res[5], strength);
        }
    }

    // Main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.println("Enter number of passwords to analyze:");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        String[] passwords = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter password " + (i + 1) + ":");
            passwords[i] = sc.nextLine();
        }

        // Display analysis
        displayResults(passwords);

        // Generate new password
        System.out.println("\nEnter desired length for strong password:");
        int len = sc.nextInt();
        String newPass = generatePassword(len);
        System.out.println("Generated Strong Password: " + newPass);
    }
}
