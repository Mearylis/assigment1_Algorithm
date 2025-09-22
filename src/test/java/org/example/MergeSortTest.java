package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MergeSortTest {

    @Test
    public void testSortRandomArray() {
        int[] arr = {5, 2, 8, 1, 9, 3};
        int[] expected = {1, 2, 3, 5, 8, 9};

        Metrics.reset();
        MergeSort.sort(arr);

        assertArrayEquals(expected, arr);
        assertTrue(Metrics.maxDepth <= Math.ceil(Math.log(arr.length) / Math.log(2)) + 2);
    }

    @Test
    public void testSortSortedArray() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};

        Metrics.reset();
        MergeSort.sort(arr);

        assertArrayEquals(expected, arr);
    }

    @Test
    public void testSortReverseArray() {
        int[] arr = {5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5};

        Metrics.reset();
        MergeSort.sort(arr);

        assertArrayEquals(expected, arr);
    }
}