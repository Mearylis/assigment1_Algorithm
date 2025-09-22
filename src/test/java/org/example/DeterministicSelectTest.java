package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class DeterministicSelectTest {

    @Test
    public void testSelectMedian() {
        int[] arr = {5, 2, 8, 1, 9, 3};
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        Metrics.reset();
        int result = DeterministicSelect.select(arr, arr.length / 2);

        assertEquals(sorted[arr.length / 2], result);
    }

    @Test
    public void testSelectFirstElement() {
        int[] arr = {5, 2, 8, 1, 9, 3};
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        Metrics.reset();
        int result = DeterministicSelect.select(arr, 0);

        assertEquals(sorted[0], result);
    }

    @Test
    public void testSelectLastElement() {
        int[] arr = {5, 2, 8, 1, 9, 3};
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        Metrics.reset();
        int result = DeterministicSelect.select(arr, arr.length - 1);

        assertEquals(sorted[arr.length - 1], result);
    }

    @Test
    public void testSelectDuplicates() {
        int[] arr = {3, 1, 2, 3, 1, 2};
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        Metrics.reset();
        int result = DeterministicSelect.select(arr, 3);

        assertEquals(sorted[3], result);
    }

    @Test
    public void testSelectSingleElement() {
        int[] arr = {42};

        Metrics.reset();
        int result = DeterministicSelect.select(arr, 0);

        assertEquals(42, result);
    }

    @Test
    public void testSelectRandomArrays() {
        java.util.Random random = new java.util.Random();

        for (int i = 0; i < 10; i++) {
            int size = 50 + random.nextInt(50);
            int[] arr = random.ints(size).toArray();
            int[] sorted = arr.clone();
            Arrays.sort(sorted);

            int k = random.nextInt(size);

            Metrics.reset();
            int result = DeterministicSelect.select(arr, k);

            assertEquals(sorted[k], result, "Failed on trial " + i + " for k=" + k);
        }
    }
}