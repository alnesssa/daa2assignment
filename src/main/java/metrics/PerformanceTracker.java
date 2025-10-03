package metrics;
// Metrics
/**
 * Tracks performance metrics such as comparisons, array accesses, and memory allocations.
 */
public class PerformanceTracker {
    private long comparisons;
    private long arrayAccesses;
    private long memoryAllocations;

    public void incrementComparisons(long count) {
        comparisons += count;
    }

    public void incrementArrayAccesses(long count) {
        arrayAccesses += count;
    }

    public void incrementMemoryAllocations(long count) {
        memoryAllocations += count;
    }

    public void reset() {
        comparisons = 0;
        arrayAccesses = 0;
        memoryAllocations = 0;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getArrayAccesses() {
        return arrayAccesses;
    }

    public long getMemoryAllocations() {
        return memoryAllocations;
    }

    @Override
    public String toString() {
        return "Metrics: " +
                "Comparisons=" + comparisons +
                ", Array Accesses=" + arrayAccesses +
                ", Memory Allocations=" + memoryAllocations;
    }
}
