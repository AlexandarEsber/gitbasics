package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LineTest {

    @Test
    void createLine() {
        Point3D point1 = new Point3D(2,2,2);
        Point3D point2 = new Point3D(3,3,2);
        Line line = new Line(point1, point2);
        assertEquals(Math.sqrt(2), line.getLength());
    }

    @Test
    void lineMax() {
        Point3D point1 = new Point3D(Double.MAX_VALUE, Double.MAX_VALUE, Double.MAX_VALUE);
        Point3D point2 = new Point3D(-Double.MAX_VALUE, -Double.MAX_VALUE, -Double.MAX_VALUE);
        Line line = new Line(point1, point2);
        assertEquals(Double.POSITIVE_INFINITY, line.getLength());
    }

    @Test
    void mockitoTest() {
        Point3D startPointMock = mock(Point3D.class);
        Point3D endPointMock = mock(Point3D.class);
        new Line(startPointMock, endPointMock);
        verify(startPointMock, times(1)).calculateDistance(endPointMock);
    }
}