package algorithms;
// Test
import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KadaneAlgorithmTest {

    @Test
    void testEmptyArray() {
        PerformanceTracker tracker = new PerformanceTracker();
        assertThrows(IllegalArgumentException.class, () ->
                KadaneAlgorithm.findMaxSubarray(new int[]{}, tracker));
    }

    @Test
    void testSingleElement() {
        PerformanceTracker tracker = new PerformanceTracker();
        KadaneAlgorithm.Result result = KadaneAlgorithm.findMaxSubarray(new int[]{5}, tracker);
        assertEquals(5, result.maxSum);
        assertEquals(0, result.startIndex);
        assertEquals(0, result.endIndex);
    }

    @Test
    void testAllNegative() {
        PerformanceTracker tracker = new PerformanceTracker();
        int[] arr = {-5, -2, -7, -3};
        KadaneAlgorithm.Result result = KadaneAlgorithm.findMaxSubarray(arr, tracker);
        assertEquals(-2, result.maxSum);
        assertEquals(1, result.startIndex);
        assertEquals(1, result.endIndex);
    }

    @Test
    void testMixedArray() {
        PerformanceTracker tracker = new PerformanceTracker();
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        KadaneAlgorithm.Result result = KadaneAlgorithm.findMaxSubarray(arr, tracker);
        assertEquals(6, result.maxSum);
        assertEquals(3, result.startIndex);
        assertEquals(6, result.endIndex);
    }
}
