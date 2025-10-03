package algorithms;
// KadaneAlgorithm
import metrics.PerformanceTracker;

/**
 * Kadane's Algorithm for finding the maximum subarray sum.
 * Includes position tracking and metrics collection.
 */
public class KadaneAlgorithm {
    public static Result findMaxSubarray(int[] arr, PerformanceTracker tracker) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Input array must not be null or empty.");
        }

        int maxSoFar = arr[0];
        int maxEndingHere = arr[0];
        int start = 0, end = 0, tempStart = 0;

        tracker.incrementMemoryAllocations(3); // variables above
        tracker.incrementArrayAccesses(1); // arr[0] access

        for (int i = 1; i < arr.length; i++) {
            tracker.incrementArrayAccesses(1);
            tracker.incrementComparisons(1);

            if (arr[i] > maxEndingHere + arr[i]) {
                maxEndingHere = arr[i];
                tempStart = i;
            } else {
                maxEndingHere = maxEndingHere + arr[i];
            }

            tracker.incrementComparisons(1);
            if (maxEndingHere > maxSoFar) {
                maxSoFar = maxEndingHere;
                start = tempStart;
                end = i;
            }
        }

        return new Result(maxSoFar, start, end);
    }

    /** Result object for Kadane’s algorithm. */
    public static class Result {
        public final int maxSum;
        public final int startIndex;
        public final int endIndex;

        public Result(int maxSum, int startIndex, int endIndex) {
            this.maxSum = maxSum;
            this.startIndex = startIndex;
            this.endIndex = endIndex;
        }

        @Override
        public String toString() {
            return "Max Sum = " + maxSum +
                    ", Start Index = " + startIndex +
                    ", End Index = " + endIndex;
        }
    }
}
