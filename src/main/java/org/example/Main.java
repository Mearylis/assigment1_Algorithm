package org.example;
import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java dac.Main <algorithm> <size>");
            System.out.println("Algorithms: mergesort, quicksort, select, closest");
            return;
        }

        String algorithm = args[0];
        int size = Integer.parseInt(args[1]);
        Random random = new Random();

        switch (algorithm) {
            case "mergesort":
                int[] arr1 = random.ints(size).toArray();
                Metrics.reset();
                MergeSort.sort(arr1);
                printMetrics("MergeSort", size);
                break;

            case "quicksort":
                int[] arr2 = random.ints(size).toArray();
                Metrics.reset();
                QuickSort.sort(arr2);
                printMetrics("QuickSort", size);
                break;

            case "select":
                int[] arr3 = random.ints(size).toArray();
                int k = size / 2;
                Metrics.reset();
                int result = DeterministicSelect.select(arr3, k);
                printMetrics("Select", size);
                System.out.println("Median: " + result);
                break;

            case "closest":
                ClosestPair.Point[] points = new ClosestPair.Point[size];
                for (int i = 0; i < size; i++) {
                    points[i] = new ClosestPair.Point(random.nextDouble(), random.nextDouble());
                }
                Metrics.reset();
                double minDist = ClosestPair.findClosestPair(points);
                printMetrics("ClosestPair", size);
                System.out.println("Min distance: " + minDist);
                break;

            default:
                System.out.println("Unknown algorithm: " + algorithm);
        }
    }

    private static void printMetrics(String algorithm, int size) {
        System.out.println(algorithm + " (n=" + size + "):");
        System.out.println("Comparisons: " + Metrics.comparisons);
        System.out.println("Allocations: " + Metrics.allocations);
        System.out.println("Max depth: " + Metrics.maxDepth);
        System.out.println();
    }
}