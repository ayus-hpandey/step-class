import java.util.*;

class FileInfo {
    String fileName;
    String extension;
    String content;

    FileInfo(String fileName, String content) {
        this.fileName = fileName;
        this.content = content;
        this.extension = extractExtension(fileName);
    }

    // Extract extension from filename
    private String extractExtension(String fileName) {
        int dotIndex = -1;
        for (int i = 0; i < fileName.length(); i++) {
            if (fileName.charAt(i) == '.') {
                dotIndex = i;
            }
        }
        return (dotIndex != -1) ? fileName.substring(dotIndex + 1) : "unknown";
    }

    // Analyze text file content
    public void analyzeText() {
        if (!extension.equals("txt")) return;

        if (content.trim().isEmpty()) {
            System.out.println("   -> [EMPTY FILE]");
            return;
        }

        int vowels = 0, consonants = 0, words = 0;
        boolean inWord = false;

        for (int i = 0; i < content.length(); i++) {
            char ch = content.charAt(i);
            if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                char lower = (char) (ch >= 'A' && ch <= 'Z' ? ch + 32 : ch); // to lowercase
                if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u')
                    vowels++;
                else
                    consonants++;
                inWord = true;
            } else {
                if (inWord) {
                    words++;
                    inWord = false;
                }
            }
        }
        if (inWord) words++; // last word

        System.out.println("   -> Words: " + words + ", Vowels: " + vowels + ", Consonants: " + consonants);
    }
}

class FileOrganizer {
    List<FileInfo> files = new ArrayList<>();

    // Add a file
    public void addFile(String fileName, String content) {
        files.add(new FileInfo(fileName, content));
    }

    // Organize files by extension
    public void organizeByExtension() {
        Map<String, List<FileInfo>> grouped = new HashMap<>();
        for (FileInfo f : files) {
            grouped.putIfAbsent(f.extension, new ArrayList<>());
            grouped.get(f.extension).add(f);
        }

        // Display organized report
        System.out.println("\n--- File Organization Report ---");
        for (String ext : grouped.keySet()) {
            System.out.println("Extension: ." + ext);
            for (FileInfo f : grouped.get(ext)) {
                System.out.println(" - " + f.fileName);
                f.analyzeText(); // analyze only if txt
            }
        }
    }
}

public class FileOrganizerMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FileOrganizer organizer = new FileOrganizer();

        System.out.print("Enter number of files: ");
        int n = sc.nextInt();
        sc.nextLine(); // clear buffer

        for (int i = 0; i < n; i++) {
            System.out.print("Enter file name: ");
            String name = sc.nextLine();
            System.out.print("Enter file content: ");
            String content = sc.nextLine();
            organizer.addFile(name, content);
        }

        organizer.organizeByExtension();
    }
}
