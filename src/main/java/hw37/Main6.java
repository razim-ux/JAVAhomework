package hw37;

public class Main6 {
    public static void main(String[] args) {
        Point point = new Point(3, 5);
        Point result = point.add(new Point(7, 5));
        System.out.println(result);
    }

    public static class Point {
        private double x;
        private double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double getX() {
            return x;
        }

        public double getY() {
            return y;
        }

        public Point add(Point other) {
            return new Point(x + other.x, y + other.y);
        }

        public void print() {
            String data = toString();
            System.out.println(data);
        }

        @Override
        public String toString() {
            return "Point{" +
                    "x=" + x +
                    ", y=" + y +
                    '}';
        }
    }
}
