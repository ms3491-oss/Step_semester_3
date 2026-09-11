package class_problems;

public class BmiCalculatorTeam {

    public static String getBmiStatus(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    public static void printWellnessReport(double[] heights, double[] weights) {
        System.out.printf("%-10s %-12s %-12s %-10s %-15s%n",
                "Person", "Height (m)", "Weight (kg)", "BMI", "Status");
        System.out.println("--------------------------------------------------------------");

        for (int index = 0; index < heights.length; index++) {
            double bmi = weights[index] / (heights[index] * heights[index]);

            System.out.printf("%-10d %-12.2f %-12.2f %-10.2f %-15s%n",
                    index + 1, heights[index], weights[index], bmi, getBmiStatus(bmi));
        }
    }

    public static void main(String[] args) {
        double[] heights = {1.75, 1.60, 1.82, 1.68, 1.72};
        double[] weights = {70, 90, 80, 62, 95};

        printWellnessReport(heights, weights);
    }
}
