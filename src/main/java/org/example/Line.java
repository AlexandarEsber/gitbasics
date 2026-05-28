package org.example;

public class Line {
    private final Point3D startPoint;
    private final Point3D endPoint;
    private double length;

    public Line(Point3D start, Point3D end) {
        this.startPoint = start;
        this.endPoint = end;
        this.calculateLength();
    }

    public void calculateLength() {
        if (startPoint == null || endPoint == null) {
            this.length = 0.0f;
            return;
        }
        this.length = this.getStartPoint().calculateDistance(this.getEndPoint());
    }

    public Point3D getStartPoint() {
        return startPoint;
    }

    public Point3D getEndPoint() {
        return endPoint;
    }

    public double getLength() {
        return length;
    }
}
