package org.example;

import java.util.Arrays;

public class DeterministicSelect {

    public static int select(int[] arr, int k) {
        Metrics.enterRecursion();
        int result = select(arr, 0, arr.length - 1, k);
        Metrics.exitRecursion();
        return result;
    }

    private static int select(int[] arr, int left, int right, int k) {
        Metrics.enterRecursion();

        if (left == right) {
            Metrics.exitRecursion();
            return arr[left];
        }

        int pivotIndex = medianOfMedians(arr, left, right);
        pivotIndex = partition(arr, left, right, pivotIndex);

        if (k == pivotIndex) {
            Metrics.exitRecursion();
            return arr[k];
        } else if (k < pivotIndex) {
            Metrics.exitRecursion();
            return select(arr, left, pivotIndex - 1, k);
        } else {
            Metrics.exitRecursion();
            return select(arr, pivotIndex + 1, right, k);
        }
    }

    private static int medianOfMedians(int[] arr, int left, int right) {
        int n = right - left + 1;
        if (n <= 5) {
            return medianOfFive(arr, left, right);
        }

        // Group by 5 and find medians
        int numGroups = (n + 4) / 5;
        int[] medians = new int[numGroups];
        Metrics.countAllocation();

        for (int i = 0; i < numGroups; i++) {
            int groupLeft = left + i * 5;
            int groupRight = Math.min(groupLeft + 4, right);
            medians[i] = medianOfFive(arr, groupLeft, groupRight);
        }

        // Recursively find median of medians
        return select(medians, 0, numGroups - 1, numGroups / 2);
    }

    private static int medianOfFive(int[] arr, int left, int right) {
        int[] temp = Arrays.copyOfRange(arr, left, right + 1);
        Metrics.countAllocation();
        Arrays.sort(temp);
        return temp[temp.length / 2];
    }

    private static int partition(int[] arr, int left, int right, int pivotIndex) {
        int pivotValue = arr[pivotIndex];
        swap(arr, pivotIndex, right);

        int storeIndex = left;
        for (int i = left; i < right; i++) {
            Metrics.countComparison();
            if (arr[i] < pivotValue) {
                swap(arr, storeIndex, i);
                storeIndex++;
            }
        }

        swap(arr, right, storeIndex);
        return storeIndex;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}