package edu.yourorg;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class InsertionSortTest {

    private void printResult(String testName, int[] input, int[] result) {
        System.out.println("=== " + testName + " ===");
        System.out.println("Input:  " + Arrays.toString(input));
        System.out.println("Result: " + Arrays.toString(result));
        System.out.println();
    }

    @Test
    void testEmptyArray() {
        InsertionSort sorter = new InsertionSort();
        int[] arr = {};
        sorter.sort(arr);
        printResult("Empty Array", new int[]{}, arr);
        assertArrayEquals(new int[]{}, arr);
    }

    @Test
    void testSingleElement() {
        InsertionSort sorter = new InsertionSort();
        int[] arr = {42};
        sorter.sort(arr);
        printResult("Single Element", new int[]{42}, arr);
        assertArrayEquals(new int[]{42}, arr);
    }

    @Test
    void testSortedArray() {
        InsertionSort sorter = new InsertionSort();
        int[] arr = {1, 2, 3, 4, 5};
        sorter.sort(arr);
        printResult("Sorted Array", new int[]{1, 2, 3, 4, 5}, arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    void testReverseArray() {
        InsertionSort sorter = new InsertionSort();
        int[] arr = {5, 4, 3, 2, 1};
        sorter.sort(arr);
        printResult("Reverse Array", new int[]{5, 4, 3, 2, 1}, arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    void testWithDuplicates() {
        InsertionSort sorter = new InsertionSort();
        int[] arr = {3, 1, 2, 3, 1};
        sorter.sort(arr);
        printResult("With Duplicates", new int[]{3, 1, 2, 3, 1}, arr);
        assertArrayEquals(new int[]{1, 1, 2, 3, 3}, arr);
    }

    @Test
    void propertyBasedRandomTest() {
        InsertionSort sorter = new InsertionSort();
        Random random = new Random();

        for (int t = 0; t < 10; t++) {
            int size = random.nextInt(10) + 5;
            int[] arr = new int[size];
            for (int i = 0; i < size; i++) arr[i] = random.nextInt(100);

            int[] inputCopy = arr.clone();
            int[] expected = arr.clone();
            Arrays.sort(expected);

            sorter.sort(arr);
            printResult("Random Test " + (t + 1), inputCopy, arr);
            assertArrayEquals(expected, arr, "Random input failed");
        }
    }
}
