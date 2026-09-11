package assignment_problems;

public class ExamHallSeatDuplicationChecker {

    public static void checkDuplicateSeats(int[] seatNumbers) {
        boolean duplicateFound = false;

        for (int firstIndex = 0; firstIndex < seatNumbers.length; firstIndex++) {
            for (int secondIndex = firstIndex + 1; secondIndex < seatNumbers.length; secondIndex++) {
                if (seatNumbers[firstIndex] == seatNumbers[secondIndex]) {
                    System.out.println("Duplicate Seat Number Found: " + seatNumbers[firstIndex]);
                    duplicateFound = true;
                    break;
                }
            }
        }

        if (!duplicateFound) {
            System.out.println("No Duplicate Seats Found");
        }
    }

    public static void main(String[] args) {
        int[] seatNumbers = {101, 102, 103, 102, 105};

        checkDuplicateSeats(seatNumbers);
    }
}
