package hw37;

public class Main99 {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(3, 5);
        Rectangle rectangle1 = new Rectangle(5, 10);
        rectangle.area();
        rectangle1.perimeter();
        System.out.println(rectangle.area());
        System.out.println(rectangle1.perimeter());
    }

    public static class Rectangle {
        double width;
        double height;

        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        public double area() {
            return width * height;
        }

        public double perimeter() {
            return 2 * (width + height);
        }

    }
}
