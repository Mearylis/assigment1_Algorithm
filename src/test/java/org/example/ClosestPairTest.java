package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;

public class ClosestPairTest {

    @Test
    public void testSimplePoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(1, 1),
                new ClosestPair.Point(3, 3)
        };

        Metrics.reset();
        double result = ClosestPair.findClosestPair(points);

        assertEquals(Math.sqrt(2), result, 1e-10);
    }

    @Test
    public void testTwoPoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(3, 4)
        };

        Metrics.reset();
        double result = ClosestPair.findClosestPair(points);

        assertEquals(5.0, result, 1e-10);
    }

    @Test
    public void testThreePoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(1, 1),
                new ClosestPair.Point(0, 1)
        };

        Metrics.reset();
        double result = ClosestPair.findClosestPair(points);

        assertEquals(1.0, result, 1e-10);
    }

    @Test
    public void testDuplicatePoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(1, 1),
                new ClosestPair.Point(1, 1),
                new ClosestPair.Point(2, 2)
        };

        Metrics.reset();
        double result = ClosestPair.findClosestPair(points);

        assertEquals(0.0, result, 1e-10);
    }

    @Test
    public void testHorizontalLine() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(1, 0),
                new ClosestPair.Point(2, 0),
                new ClosestPair.Point(3, 0)
        };

        Metrics.reset();
        double result = ClosestPair.findClosestPair(points);

        assertEquals(1.0, result, 1e-10);
    }

    @Test
    public void testVerticalLine() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(0, 1),
                new ClosestPair.Point(0, 2),
                new ClosestPair.Point(0, 3)
        };

        Metrics.reset();
        double result = ClosestPair.findClosestPair(points);

        assertEquals(1.0, result, 1e-10);
    }

    @Test
    public void testBruteForceComparison() {
        Random random = new Random(42);
        ClosestPair.Point[] points = new ClosestPair.Point[20];

        for (int i = 0; i < points.length; i++) {
            points[i] = new ClosestPair.Point(random.nextDouble() * 100, random.nextDouble() * 100);
        }

        // Brute force O(n^2)
        double bruteForceMin = Double.POSITIVE_INFINITY;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                double dist = points[i].distanceTo(points[j]);
                if (dist < bruteForceMin) {
                    bruteForceMin = dist;
                }
            }
        }

        Metrics.reset();
        double algorithmMin = ClosestPair.findClosestPair(points);

        assertEquals(bruteForceMin, algorithmMin, 1e-10);
    }

    @Test
    public void testSmallRandomArrays() {
        Random random = new Random(42);

        for (int size = 2; size <= 10; size++) {
            ClosestPair.Point[] points = new ClosestPair.Point[size];
            for (int i = 0; i < size; i++) {
                points[i] = new ClosestPair.Point(random.nextDouble() * 100, random.nextDouble() * 100);
            }

            // Brute force for validation
            double expected = Double.POSITIVE_INFINITY;
            for (int i = 0; i < size; i++) {
                for (int j = i + 1; j < size; j++) {
                    double dist = points[i].distanceTo(points[j]);
                    if (dist < expected) {
                        expected = dist;
                    }
                }
            }

            Metrics.reset();
            double actual = ClosestPair.findClosestPair(points);

            assertEquals(expected, actual, 1e-10, "Failed for size " + size);
        }
    }
}