package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point point) {
        points.add(point);
    }

    private double side(int i) {
        Point current = points.get(i);
        Point next = points.get((i + 1) % points.size());
        return current.distance(next);
    }

    public double calculatePerimeter() {
        if (points.size() < 2) {
            return 0;
        }
        double perimeter = 0;
        for (int i = 0; i < points.size(); i++) {
            perimeter += side(i);
        }
        return perimeter;
    }

    public double getAverageSide() {
        if (points.size() < 2) {
            return 0;
        }
        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        if (points.size() < 2) {
            return 0;
        }
        double longest = 0;
        for (int i = 0; i < points.size(); i++) {
            if (side(i) > longest) {
                longest = side(i);
            }
        }
        return longest;
    }

    public double getLongest() {
        return getLongestSide();
    }
}
