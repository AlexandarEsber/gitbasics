import org.example.Line;
import org.example.Point3D;

void main() {
    System.out.println("Hello Not Alex!");
    Point3D point1 = new Point3D(2,2, 0);
    Point3D point2 = new Point3D(3,3, 0);

    Line line = new Line(point1, point2);
    System.out.println(line.getLength());
}

