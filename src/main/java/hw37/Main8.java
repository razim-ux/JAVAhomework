package hw37;

public class Main8 {
    public static void main(String[] args) {
        System.out.println(new Square(4.0).area());
    }

    public static class Square {
        double side;

        public Square(double side) {
            this.side = side;
        }

        public double area() {
            return side * side;
        }
    }
}
