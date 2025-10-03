package cli;
// CLI
import algorithms.KadaneAlgorithm;
import metrics.PerformanceTracker;

import java.util.Random;
import java.util.Scanner;

/**
 * Command-line interface for testing Kadane's Algorithm with various input sizes.
 */
public class BenchmarkRunner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PerformanceTracker tracker = new PerformanceTracker();

        System.out.println("Kadane's Algorithm CLI");
        System.out.print("Enter array size: ");
        int size = scanner.nextInt();

        int[] arr = generateRandomArray(size);
        tracker.reset();

        try {
            KadaneAlgorithm.Result result = KadaneAlgorithm.findMaxSubarray(arr, tracker);
            System.out.println(result);
            System.out.println(tracker);
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static int[] generateRandomArray(int size) {
        Random random = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(200) - 100; // values from -100 to +100
        }
        return arr;
    }
}
