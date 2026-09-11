package assignment_problems;

public class WarehouseInventoryBalancer {

    public static void analyzeInventory(int[] sectionA, int[] sectionB) {
        if (sectionA.length != sectionB.length) {
            System.out.println("Error: Both arrays must have equal length.");
            return;
        }

        int sectionATotal = 0;
        int sectionBTotal = 0;

        for (int quantity : sectionA) {
            sectionATotal += quantity;
        }

        for (int quantity : sectionB) {
            sectionBTotal += quantity;
        }

        String status = sectionATotal == sectionBTotal ? "Balanced" : "Not Balanced";

        int highestQuantity = sectionA[0];
        String highestSection = "Section A";
        int highestIndex = 0;

        for (int index = 0; index < sectionA.length; index++) {
            if (sectionA[index] > highestQuantity) {
                highestQuantity = sectionA[index];
                highestSection = "Section A";
                highestIndex = index;
            }

            if (sectionB[index] > highestQuantity) {
                highestQuantity = sectionB[index];
                highestSection = "Section B";
                highestIndex = index;
            }
        }

        System.out.println("Section A Total: " + sectionATotal);
        System.out.println("Section B Total: " + sectionBTotal);
        System.out.println("Status: " + status);
        System.out.println("Highest Quantity: " + highestQuantity
                + " (" + highestSection + ", Item " + (highestIndex + 1) + ")");
    }

    public static void main(String[] args) {
        int[] sectionA = {20, 15, 30};
        int[] sectionB = {25, 10, 30};

        analyzeInventory(sectionA, sectionB);
    }
}
