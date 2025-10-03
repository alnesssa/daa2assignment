# Kadane's Algorithm Project

## Description
This project implements **Kadane's Algorithm** in Java for finding the maximum subarray sum with position tracking (start and end indices).  
The implementation is built with a strong focus on **code quality, performance tracking, and empirical validation**.  
It is organized as a Maven project and includes unit tests, metrics collection, and a command-line interface (CLI) for benchmarking on different input sizes.

---

## Features
- **Maximum Subarray Sum:** Efficient linear-time solution O(n).
- **Position Tracking:** Returns both the maximum sum and the subarray indices.
- **Edge Cases:** Handles empty arrays, single elements, and arrays with all negative numbers.
- **Performance Metrics:** Tracks comparisons, array accesses, and memory allocations.
- **CLI Benchmarking:** Allows testing with random input arrays of different sizes.

---

## Code Quality Standards
This project follows strict standards for clarity and maintainability:
- **Clean and Readable Java Code:** Classes are organized into clear packages (`algorithms`, `metrics`, `cli`), with Javadoc-style documentation.
- **Unit Tests:** Comprehensive test coverage for edge cases, including empty arrays, single-element arrays, duplicate values, and fully negative arrays.
- **Input Validation & Error Handling:** Empty arrays throw `IllegalArgumentException`. Invalid CLI input is handled gracefully.
- **Metrics Collection:** Performance counters include comparisons, array accesses, and memory allocations.
- **CLI Interface:** User-friendly benchmark runner with configurable input sizes.

---

## Performance Considerations
The implementation is optimized for speed and memory efficiency:
- **Optimized Algorithm:** Kadane’s Algorithm already runs in linear time O(n) and is asymptotically optimal.
- **Operation Tracking:** Counts comparisons, array accesses, and memory allocations for empirical validation.
- **Memory Efficiency:** Requires only a few variables in addition to the input array (O(1) extra space).
- **Edge Case Handling:** Ensures stability for empty arrays, single elements, and negative-only arrays without performance degradation.

---

## Complexity Analysis
- **Time Complexity:**
    - Best Case: Θ(n)
    - Average Case: Θ(n)
    - Worst Case: Θ(n)

- **Space Complexity:**
    - O(1) auxiliary memory

This confirms Kadane’s Algorithm is both time-optimal and memory-efficient.

---

## Usage

### Run Unit Tests
```bash
mvn test
