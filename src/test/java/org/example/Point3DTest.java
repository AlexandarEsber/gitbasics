package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Point3DTest {

    @Test
    void pointNormal() {
        Point3D point = new Point3D(1.0f, 1.0f, 1.0f);
        assertEquals(1.0f, point.getX());
    }

    @Test
    void pointMax() {
        Point3D point = new Point3D(Double.MAX_VALUE, Double.MAX_VALUE, Double.MAX_VALUE);
        assertEquals(Double.MAX_VALUE, point.getX());
    }
}