package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuickSortTest {

    @Test
    public void testSortRandomArray() {
        int[] arr = {5, 2, 8, 1, 9, 3};
        int[] expected = {1, 2, 3, 5, 8, 9};

        Metrics.reset();
        QuickSort.sort(arr);

        assertArrayEquals(expected, arr);
        // QuickSort depth should be O(log n)
        assertTrue(Metrics.maxDepth <= 2 * Math.ceil(Math.log(arr.length) / Math.log(2)) + 5);
    }

    @Test
    public void testSortSortedArray() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};

        Metrics.reset();
        QuickSort.sort(arr);

        assertArrayEquals(expected, arr);
    }

    @Test
    public void testSortReverseArray() {
        int[] arr = {5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5};

        Metrics.reset();
        QuickSort.sort(arr);

        assertArrayEquals(expected, arr);
    }

    @Test
    public void testSortDuplicates() {
        int[] arr = {3, 1, 2, 3, 1, 2};
        int[] expected = {1, 1, 2, 2, 3, 3};

        Metrics.reset();
        QuickSort.sort(arr);

        assertArrayEquals(expected, arr);
    }

    @Test
    public void testSortSingleElement() {
        int[] arr = {42};
        int[] expected = {42};

        Metrics.reset();
        QuickSort.sort(arr);

        assertArrayEquals(expected, arr);
        assertEquals(0, Metrics.maxDepth); // No recursion for single element
    }

    @Test
    public void testSortEmptyArray() {
        int[] arr = {};
        int[] expected = {};

        Metrics.reset();
        QuickSort.sort(arr);

        assertArrayEquals(expected, arr);
    }
}