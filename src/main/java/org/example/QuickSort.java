package org.example;


import java.util.Random;

public class QuickSort {
    private static final Random random = new Random();

    public static void sort(int[] arr) {
        Metrics.enterRecursion();
        quickSort(arr, 0, arr.length - 1);
        Metrics.exitRecursion();
    }

    private static void quickSort(int[] arr, int left, int right) {
        Metrics.enterRecursion();

        while (left < right) {
            if (right - left <= 15) {
                insertionSort(arr, left, right);
                break;
            }

            int pivotIndex = partition(arr, left, right);

            // Recurse on smaller partition first
            if (pivotIndex - left < right - pivotIndex) {
                quickSort(arr, left, pivotIndex - 1);
                left = pivotIndex + 1;
            } else {
                quickSort(arr, pivotIndex + 1, right);
                right = pivotIndex - 1;
            }
        }

        Metrics.exitRecursion();
    }

    private static int partition(int[] arr, int left, int right) {
        // Randomized pivot
        int randomIndex = left + random.nextInt(right - left + 1);
        swap(arr, randomIndex, right);

        int pivot = arr[right];
        int i = left - 1;

        for (int j = left; j < right; j++) {
            Metrics.countComparison();
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, right);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static void insertionSort(int[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= left) {
                Metrics.countComparison();
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
        }
    }
}