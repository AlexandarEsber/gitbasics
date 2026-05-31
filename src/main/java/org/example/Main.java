import org.example.Line;
import org.example.Point2D;
import org.example.Point3D;

void main() {
    System.out.println("Hello World!");
    Point3D point1 = new Point3D(2,2, 0);
    Point3D point2 = new Point3D(3,3, 0);

    Line line = new Line(point1, point2);
    System.out.println(line.getLength());

    Point2D point2D1 = new Point2D(10.0,15.5);
    System.out.println(point2D1.getX());
    System.out.println(point2D1.getY());
}

