package org.example;


import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {

    public static class Point {
        public final double x;
        public final double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double distanceTo(Point other) {
            Metrics.countComparison();
            double dx = this.x - other.x;
            double dy = this.y - other.y;
            return Math.sqrt(dx * dx + dy * dy);
        }
    }

    public static double findClosestPair(Point[] points) {
        Metrics.enterRecursion();

        // Sort by x coordinate
        Point[] pointsByX = Arrays.copyOf(points, points.length);
        Metrics.countAllocation();
        Arrays.sort(pointsByX, Comparator.comparingDouble(p -> p.x));

        double result = closestPair(pointsByX, 0, pointsByX.length - 1);
        Metrics.exitRecursion();
        return result;
    }

    private static double closestPair(Point[] points, int left, int right) {
        Metrics.enterRecursion();

        if (right - left <= 3) {
            // Brute force for small arrays
            double minDist = Double.POSITIVE_INFINITY;
            for (int i = left; i <= right; i++) {
                for (int j = i + 1; j <= right; j++) {
                    double dist = points[i].distanceTo(points[j]);
                    if (dist < minDist) {
                        minDist = dist;
                    }
                }
            }
            Metrics.exitRecursion();
            return minDist;
        }

        int mid = left + (right - left) / 2;
        double leftMin = closestPair(points, left, mid);
        double rightMin = closestPair(points, mid + 1, right);
        double minDist = Math.min(leftMin, rightMin);

        // Check strip
        double midX = points[mid].x;
        Point[] strip = new Point[right - left + 1];
        Metrics.countAllocation();
        int stripSize = 0;

        for (int i = left; i <= right; i++) {
            if (Math.abs(points[i].x - midX) < minDist) {
                strip[stripSize++] = points[i];
            }
        }

        // Sort strip by y coordinate
        Arrays.sort(strip, 0, stripSize, Comparator.comparingDouble(p -> p.y));

        for (int i = 0; i < stripSize; i++) {
            for (int j = i + 1; j < stripSize && (strip[j].y - strip[i].y) < minDist; j++) {
                double dist = strip[i].distanceTo(strip[j]);
                if (dist < minDist) {
                    minDist = dist;
                }
            }
        }

        Metrics.exitRecursion();
        return minDist;
    }
}