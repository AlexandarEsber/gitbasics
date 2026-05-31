package org.example;

public class Point2D {
    private final double x;
    private final double y;

    public Point2D(final double x,final double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double calculateDistance(Point3D otherPoint) {
        return Math.sqrt(Math.pow(otherPoint.getX() - this.getX(), 2) +
                Math.pow(otherPoint.getY() - this.getY(), 2)
        );
    }
}
