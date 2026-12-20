package models;

import java.util.ArrayList;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private final ArrayList<Point> points;

    public Shape() {
        this.points = new ArrayList<>();
    }

    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        if (point != null) {
            points.add(point);
        }
    }

    // calculatePerimeter()
    public double calculatePerimeter() {
        int size = points.size();
        if (size < 2) {
            return 0.0;
        }
        if (size == 2) {
            return points.get(0).distance(points.get(1));
        }

        double perimeter = 0.0;
        for (int i = 0; i < size; i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % size);
            perimeter += current.distance(next);
        }
        return perimeter;
    }

    // getAverageSide()
    public double getAverageSide() {
        int size = points.size();
        if (size < 2) {
            return 0.0;
        }
        int sideCount = (size == 2) ? 1 : size;
        return calculatePerimeter() / sideCount;
    }

    // getLongestSide()
    public double getLongestSide() {
        int size = points.size();
        if (size < 2) {
            return 0.0;
        }
        if (size == 2) {
            return points.get(0).distance(points.get(1));
        }

        double longest = 0.0;
        for (int i = 0; i < size; i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % size);
            double side = current.distance(next);
            if (side > longest) {
                longest = side;
            }
        }
        return longest;
    }
}
