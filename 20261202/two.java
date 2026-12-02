import java.lang.Math;

public class two {

    interface Shape {
        abstract double area();
        abstract double perimeter();
    }

    abstract class AbstractShape implements Shape {

        private String name;

        AbstractShape(String name) {
            this.name = name;
        }

        String getname() {
            return name;
        }
    }

    class Circle extends AbstractShape {

        double radius;

        Circle(double radius) { this.radius = radius; }

        double area() {
            return Math.PI * radius * radius;
        }

        double perimeter() {
            return Math.PI * radius * 2;
        }
    }

    class Rectangle extends AbstractShape {

        double length, width;

        Rectangle(double length, double width) { this.length = length; this.width = width; }

        double area() {
            return length * width;
        }

        double perimeter() {
            return 2 * length * width;
        }
    }

    public class test {

        public void main() {
            Shape shapearr[]; shapearr = new Shape[2];
        }
    }
}