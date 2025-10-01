package edu.yourorg;

import org.junit.jupiter.api.Test;
import java.util.Random;
import java.util.Arrays;

class InsertionSortPerformanceTest {

    @Test
    void testScalability() {
        InsertionSort sorter = new InsertionSort();
        Random rand = new Random();

        int[] sizes = {100, 1000, 5000, 10000};
        for (int n : sizes) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = rand.nextInt(10000);

            int[] copy = arr.clone();

            long start = System.nanoTime();
            sorter.sort(arr);
            long end = System.nanoTime();

            Arrays.sort(copy);
            assert Arrays.equals(arr, copy);

            System.out.println("n=" + n + " → time(ns): " + (end - start));
        }
    }
}
