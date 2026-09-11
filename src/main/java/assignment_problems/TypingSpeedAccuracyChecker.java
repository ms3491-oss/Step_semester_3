package assignment_problems;

public class TypingSpeedAccuracyChecker {

    public static void checkTypingAccuracy(String original, String typed) {
        int totalCharacters = original.length();
        int matchedCharacters = 0;
        int firstMismatchPosition = -1;

        if (original.length() != typed.length()) {
            System.out.println("Error: The two strings must have equal length.");
            return;
        }

        for (int index = 0; index < totalCharacters; index++) {
            if (original.charAt(index) == typed.charAt(index)) {
                matchedCharacters++;
            } else if (firstMismatchPosition == -1) {
                firstMismatchPosition = index;
            }
        }

        double accuracy = (matchedCharacters / (double) totalCharacters) * 100;

        System.out.printf("Matched: %d/%d | Accuracy: %.2f%%%n",
                matchedCharacters, totalCharacters, accuracy);

        if (firstMismatchPosition == -1) {
            System.out.println("No Mismatches");
        } else {
            System.out.println("First Mismatch at position "
                    + (firstMismatchPosition + 1)
                    + " ('" + original.charAt(firstMismatchPosition)
                    + "' vs '" + typed.charAt(firstMismatchPosition) + "')");
        }
    }

    public static void main(String[] args) {
        String original = "hello world";
        String typed = "hello worlt";

        checkTypingAccuracy(original, typed);
    }
}
