public class Q1_StudentScoreAnalysis {

    public static void main(String[] args) {

        int[][] scores = {
                {8, 18, 25, 40},
                {7, 15, 20, 35},
                {10, 20, 28, 42},
                {6, 16, 22, 30},
                {9, 19, 27, 45}
        };

        int numStudents = scores.length;
        int numItems = scores[0].length;

        int[] totals = new int[numStudents];

        for (int i = 0; i < numStudents; i++) {
            int sum = 0;
            for (int j = 0; j < numItems; j++) {
                sum += scores[i][j];
            }
            totals[i] = sum;
            System.out.println("Student " + (i + 1) + " Total = " + totals[i]);
        }

        int highest = totals[0];
        int lowest = totals[0];

        for (int i = 1; i < numStudents; i++) {
            if (totals[i] > highest) {
                highest = totals[i];
            }
            if (totals[i] < lowest) {
                lowest = totals[i];
            }
        }

        int sumAll = 0;
        for (int i = 0; i < numStudents; i++) {
            sumAll += totals[i];
        }
        double average = (double) sumAll / numStudents;

        System.out.println();
        System.out.println("Average = " + average);
        System.out.println("Highest = " + highest);
        System.out.println("Lowest = " + lowest);

        System.out.println();
        System.out.println("Students above average:");
        for (int i = 0; i < numStudents; i++) {
            if (totals[i] > average) {
                System.out.println("Student " + (i + 1));
            }
        }

        String[] itemNames = {"Quiz", "Assignment", "Midterm", "Final"};
        double[] itemAverages = new double[numItems];

        for (int j = 0; j < numItems; j++) {
            int itemSum = 0;
            for (int i = 0; i < numStudents; i++) {
                itemSum += scores[i][j];
            }
            itemAverages[j] = (double) itemSum / numStudents;
        }

        System.out.println();
        System.out.println("Average per category:");
        for (int j = 0; j < numItems; j++) {
            System.out.println(itemNames[j] + " Average = " + itemAverages[j]);
        }
    }
}