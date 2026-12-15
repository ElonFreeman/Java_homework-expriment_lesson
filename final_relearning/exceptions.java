public class exceptions {
    public static class InvalidShapeException extends Exception {
        public InvalidShapeException(String msg) {super(msg);}
    }

    interface Shape {
        double getArea();
        double getPerimeter();
    }

    static class Circle implements Shape {
        private double radius;
        Circle(double radius) throws InvalidShapeException {
            if(radius<=0) {
                throw new InvalidShapeException("radius must bigger than zero.");
            } else {
                this.radius=radius;
            }
        }

        @Override
        public double getArea() { return Math.PI*radius*radius; }
        @Override
        public double getPerimeter() { return Math.PI*radius*2; }
    }
    static class Rectangle implements Shape {
        private double length,width;
        Rectangle(double length,double width) throws InvalidShapeException {
            if(length<=0 || width<=0) {
                throw new InvalidShapeException("length or width must bigger than zero.");
            } else {
                this.length=length;
                this.width=width;
            }
        }

        @Override
        public double getArea() { return width*length; }
        @Override
        public double getPerimeter() { return (length+width)*2; }
    }

    public class ShapeTest {
        public static void main(String args[]) {
            Shape[] shapes=new Shape[3];
            try {
                shapes[0]=new Circle(5);
                shapes[1]=new Rectangle(2,7);
                shapes[2]=new Circle(-8);
            } catch (InvalidShapeException e) {
                System.out.println(e.getMessage());
            }

            double totalarea=0;
            for(Shape s:shapes) {
                if(s!=null) {
                    totalarea+=s.getArea();
                }
            }
            System.out.println(totalarea);
        }
    }
}

