package org.example;

public class Point3D {
    private final double x;
    private final double y;
    private final double z;

    public Point3D(final double x,final double y,final double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public double calculateDistance(Point3D otherPoint) {
        return Math.sqrt(Math.pow(otherPoint.getX() - this.getX(), 2) +
                        Math.pow(otherPoint.getY() - this.getY(), 2) +
                        Math.pow(otherPoint.getZ() - this.getZ(), 2)
        );
    }
}
