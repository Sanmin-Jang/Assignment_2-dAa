package edu.yourorg;
import java.util.Arrays;
import java.util.Random;

public class InsertionSort {

    private long comparisons = 0;
    private long swaps = 0;
    private long arrayAccesses = 0;

    /**
     * Sorts an integer array using optimized Insertion Sort.
     */
    public void sort(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Input array cannot be null");
        }
        if (arr.length <= 1) return;

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            arrayAccesses++;

            //find insertion index using binary search
            int insertPos = binarySearch(arr, 0, i - 1, key);

            // Shift elements to the right
            int j = i - 1;
            while (j >= insertPos) {
                arr[j + 1] = arr[j];
                arrayAccesses += 2;
                swaps++;
                j--;
            }

            // Insert key
            arr[insertPos] = key;
            arrayAccesses++; // write key
        }
    }

    /**
     * Binary search to find insertion position.
     * This reduces comparisons for nearly-sorted arrays.
     */
    private int binarySearch(int[] arr, int left, int right, int key) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            comparisons++;
            arrayAccesses++;
            if (arr[mid] == key) {
                return mid + 1;
            } else if (arr[mid] < key) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }

    /**
     * Prints collected performance metrics.
     */
    public void printMetrics() {
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Shifts/Swaps: " + swaps);
        System.out.println("Array Accesses: " + arrayAccesses);
    }

    /**
     *CLI interface for testing the algorithm with random arrays.
     */
    public static void main(String[] args) {
        int n = (args.length > 0) ? Integer.parseInt(args[0]) : 10;
        Random rand = new Random();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = rand.nextInt(1000);

        System.out.println("Original array: " + Arrays.toString(arr));

        InsertionSort sorter = new InsertionSort();

        long start = System.nanoTime();
        sorter.sort(arr);
        long end = System.nanoTime();

        System.out.println("Sorted array:   " + Arrays.toString(arr));
        sorter.printMetrics();
        System.out.println("Execution Time (ns): " + (end - start));
    }
}

