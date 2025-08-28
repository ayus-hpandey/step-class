import java.util.Scanner;

public class TextCompression {

    // Count character frequency without HashMap
    public static Object[] countFrequency(String text) {
        char[] chars = new char[100];   // unique characters
        int[] freq = new int[100];      // frequencies
        int uniqueCount = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            int found = -1;

            for (int j = 0; j < uniqueCount; j++) {
                if (chars[j] == ch) {
                    found = j;
                    break;
                }
            }

            if (found != -1) {
                freq[found]++;
            } else {
                chars[uniqueCount] = ch;
                freq[uniqueCount] = 1;
                uniqueCount++;
            }
        }

        char[] uniqueChars = new char[uniqueCount];
        int[] frequencies = new int[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            uniqueChars[i] = chars[i];
            frequencies[i] = freq[i];
        }

        return new Object[]{uniqueChars, frequencies};
    }

    // Generate compression codes
    public static String[][] generateCodes(char[] chars, int[] freq) {
        String[] codeTable = new String[chars.length];
        String symbols = "0123456789!@#$%^&*abcdefghijklmnopqrstuvwxyz";

        for (int i = 0; i < chars.length; i++) {
            codeTable[i] = String.valueOf(symbols.charAt(i));
        }

        String[][] mapping = new String[chars.length][2];
        for (int i = 0; i < chars.length; i++) {
            mapping[i][0] = String.valueOf(chars[i]); // original char
            mapping[i][1] = codeTable[i];             // compressed code
        }
        return mapping;
    }

    // Compress text
    public static String compress(String text, String[][] mapping) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            for (int j = 0; j < mapping.length; j++) {
                if (mapping[j][0].charAt(0) == ch) {
                    sb.append(mapping[j][1]);
                    break;
                }
            }
        }
        return sb.toString();
    }

    // Decompress text
    public static String decompress(String compressed, String[][] mapping) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < compressed.length(); i++) {
            char ch = compressed.charAt(i);
            for (int j = 0; j < mapping.length; j++) {
                if (mapping[j][1].charAt(0) == ch) {
                    sb.append(mapping[j][0]);
                    break;
                }
            }
        }
        return sb.toString();
    }

    // Display frequency and mapping table
    public static void displayAnalysis(char[] chars, int[] freq, String[][] mapping,
                                       String original, String compressed, String decompressed) {
        System.out.println("\nCharacter Frequency Table:");
        System.out.printf("%-10s %-10s %-10s\n", "Char", "Freq", "Code");
        System.out.println("---------------------------------");
        for (int i = 0; i < chars.length; i++) {
            System.out.printf("%-10s %-10d %-10s\n", chars[i], freq[i], mapping[i][1]);
        }

        System.out.println("\nOriginal Text: " + original);
        System.out.println("Compressed Text: " + compressed);
        System.out.println("Decompressed Text: " + decompressed);

        double ratio = (double) compressed.length() / original.length();
        double efficiency = (1 - ratio) * 100;

        System.out.printf("\nCompression Ratio: %.2f\n", ratio);
        System.out.printf("Compression Efficiency: %.2f%%\n", efficiency);
    }

    // Main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.println("Enter text to compress:");
        String text = sc.nextLine();

        // Step 1: Frequency
        Object[] result = countFrequency(text);
        char[] chars = (char[]) result[0];
        int[] freq = (int[]) result[1];

        // Step 2: Generate codes
        String[][] mapping = generateCodes(chars, freq);

        // Step 3: Compress
        String compressed = compress(text, mapping);

        // Step 4: Decompress
        String decompressed = decompress(compressed, mapping);

        // Step 5: Display analysis
        displayAnalysis(chars, freq, mapping, text, compressed, decompressed);
    }
}
