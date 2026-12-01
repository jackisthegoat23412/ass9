import java.util.Random;
import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        int[] dataPoints = new int[ 100 ];

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i] + " | ");
        }
        System.out.println();

        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }
        double average = (double) sum / dataPoints.length;

        System.out.println("The sum of the random array dataPoints is: " + sum);
        System.out.println("The average of the random array dataPoints is: " + average);

        int searchTarget = SafeInput.getRangedInt(in, "Enter an integer value between 1 and 100", 1, 100);
        int count = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchTarget) {
                count++;
            }
        }
        System.out.println("The value " + searchTarget + " was found " + count + " time(s) in the dataPoints array.");

        int firstTarget = SafeInput.getRangedInt(in, "Enter another integer value to find its first position", 1, 100);
        boolean found = false;

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == firstTarget) {
                System.out.println("The value " + firstTarget + " was found at array index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("The value " + firstTarget + " was not found in the array.");
        }

        int min = dataPoints[ 0 ];
        int max = dataPoints[ 0 ];

        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }
        System.out.println("The minimum value in the dataPoints array is: " + min);
        System.out.println("The maximum value in the dataPoints array is: " + max);

        double[] doubleDataPoints = new double[dataPoints.length];
        for (int i = 0; i < dataPoints.length; i++) {
            doubleDataPoints[i] = dataPoints[i];
        }
        System.out.println("Average of dataPoints is: " + getAverage(doubleDataPoints));
    }

    public static double getAverage(double values[]) {
        double sum = 0;
        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }
        return sum / values.length;
    }
}
