package hw37;

public class Main98 {
    public static void main(String[] args) {
        Point point = new Point(3.0, 4.0);
        point.distanceToOrigin();
        System.out.println(point.distanceToOrigin());
    }

    public static class Point {
        double x;
        double y;

        public Point(double x1, double y1) {
        this.x = x1;
        this.y = y1;
        }

        public double distanceToOrigin() {
            return Math.sqrt(x * x + y * y);
        }


    }
}

