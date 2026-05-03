import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class GradeAnalyzer {

    public static void main(String[] args) throws FileNotFoundException {

        // Create array to hold scores (you can adjust size as needed)
        int[] scores = new int[100];       // max 100 scores allowed
        int count = readScores(scores);    // returns actual number of scores

        // Calculate average
        double average = calculateAverage(scores, count);

        // Count grades
        int[] gradeCounts = countGrades(scores, count);

        // Count how many are below average
        int belowAvg = 0;
        for (int i = 0; i < count; i++) {
            if (scores[i] < average) {
                belowAvg++;
            }
        }

        // ----------- OUTPUT REPORT -----------
        System.out.println("Grade Distribution Report");
        System.out.println("------------------------------");
        System.out.println("A (90-100): " + gradeCounts[0] + " students");
        System.out.println("B (80-89):  " + gradeCounts[1] + " students");
        System.out.println("C (70-79):  " + gradeCounts[2] + " students");
        System.out.println("D (60-69):  " + gradeCounts[3] + " students");
        System.out.println("F (0-59):   " + gradeCounts[4] + " students");
        System.out.println();
        System.out.printf("Class Average: %.2f\n", average);
        System.out.println("Number of students below average: " + belowAvg);
    }

    // -----------------------------------------------------------------
    // METHOD 1: Read scores from the file into array, return count
    // -----------------------------------------------------------------
    public static int readScores(int[] scores) throws FileNotFoundException {

        File file = new File("scores.txt");   // Make sure file is in project folder
        Scanner input = new Scanner(file);

        int count = 0;
        while (input.hasNextInt()) {
            scores[count] = input.nextInt();
            count++;
        }

        input.close();
        return count;   // return how many scores were actually read
    }

    // -----------------------------------------------------------------
    // METHOD 2: Calculate average
    // -----------------------------------------------------------------
    public static double calculateAverage(int[] scores, int count) {

        int total = 0;
        for (int i = 0; i < count; i++) {
            total += scores[i];
        }

        return (double) total / count;
    }

    // -----------------------------------------------------------------
    // METHOD 3: Count grades A–F
    // Returns array: [A, B, C, D, F]
    // -----------------------------------------------------------------
    public static int[] countGrades(int[] scores, int count) {

        int[] gradeCounts = new int[5];

        for (int i = 0; i < count; i++) {

            int s = scores[i];

            if (s >= 90)
                gradeCounts[0]++;   // A
            else if (s >= 80)
                gradeCounts[1]++;   // B
            else if (s >= 70)
                gradeCounts[2]++;   // C
            else if (s >= 60)
                gradeCounts[3]++;   // D
            else
                gradeCounts[4]++;   // F
        }

        return gradeCounts;
    }
}
