package hw37;

public class Main5 {
    public static void main(String[] args) {
        Vector vector = new Vector(3, 5, 1);
        Vector vector1 = new Vector(2, 5, 2);

        Vector result = vector.add(new Vector(5, 5, 5));
        result.printInfo();
        Vector vector2;
        Vector vector3 = null;
    }

    public static class Vector {
        private double x, y, z;

        public Vector(double x, double y, double z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }

        public double getY() {
            return y;
        }

        public double getX() {
            return x;
        }

        public double getZ() {
            return z;
        }

        public Vector add(Vector other) {
            return new Vector(x + other.x, y + other.y, z + other.z);
            // изучить ананимные обьекты.
        }

        public void printInfo() {
            String data = toString();
            System.out.println(data);
        }

        @Override
        public String toString() {
            return "Vector{" +
                    "x=" + x +
                    ", y=" + y +
                    ", z=" + z +
                    '}';
        }
    }
}
