import java.util.Scanner;

public class SpellChecker {

    // Method to split sentence into words without using split()
    public static String[] splitSentence(String sentence) {
        int n = sentence.length();
        String[] words = new String[100]; // assuming max 100 words
        int count = 0, start = 0;

        for (int i = 0; i <= n; i++) {
            if (i == n || sentence.charAt(i) == ' ' || sentence.charAt(i) == '.' || sentence.charAt(i) == ',') {
                if (start < i) {
                    words[count++] = sentence.substring(start, i);
                }
                start = i + 1;
            }
        }

        // Copy exact words into new array
        String[] result = new String[count];
        for (int i = 0; i < count; i++) {
            result[i] = words[i];
        }
        return result;
    }

    // Method to calculate string distance
    public static int stringDistance(String a, String b) {
        int lenA = a.length(), lenB = b.length();
        int distance = Math.abs(lenA - lenB);

        int minLen = Math.min(lenA, lenB);
        for (int i = 0; i < minLen; i++) {
            if (a.charAt(i) != b.charAt(i)) {
                distance++;
            }
        }
        return distance;
    }

    // Method to find closest match
    public static String findClosest(String word, String[] dictionary) {
        int minDist = Integer.MAX_VALUE;
        String closest = word;

        for (String dictWord : dictionary) {
            int dist = stringDistance(word.toLowerCase(), dictWord.toLowerCase());
            if (dist < minDist) {
                minDist = dist;
                closest = dictWord;
            }
        }
        return (minDist <= 2) ? closest : word; // suggest only if distance ≤ 2
    }

    // Display results in table
    public static void displayResults(String[] words, String[] dictionary) {
        System.out.printf("%-15s %-15s %-10s %-12s\n", "Word", "Suggestion", "Distance", "Status");
        System.out.println("-----------------------------------------------------------");

        for (String w : words) {
            String suggestion = findClosest(w, dictionary);
            int dist = stringDistance(w.toLowerCase(), suggestion.toLowerCase());

            String status = (dist == 0) ? "Correct" : "Misspelled";
            System.out.printf("%-15s %-15s %-10d %-12s\n", w, suggestion, dist, status);
        }
    }

    // Main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Dictionary
        String[] dictionary = {"hello", "world", "java", "programming", "spell", "checker"};

        // Input sentence
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();

        // Process
        String[] words = splitSentence(sentence);

        // Display result
        displayResults(words, dictionary);
    }
}
