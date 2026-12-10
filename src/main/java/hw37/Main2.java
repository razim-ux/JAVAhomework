package hw37;

public class Main2 {
    public static void main(String[] args) {
        Restangle restangle = new Restangle(3, 5);
        Restangle restangle1 = new Restangle(5, 5);
        restangle.printInfo();
        restangle1.printInfo();
    }

    public static class Restangle {
        private double widht;
        private double height;
        private static int count = 0;


        public Restangle(double widht, double height) {
            this.widht = widht;
            this.height = height;
            count++;
        }

        public double area(double widht, double height) {
            return widht * height;
        }

        public double perimeter(double widht, double height) {
            return 2 * (widht + height);
        }

        public int getCount(int count) {
            return count;
        }

        public double getHeight() {
            return height;
        }

        public void setHeight(double height) {
            this.height = height;
        }

        public double getWidht() {
            return widht;
        }

        public void setWidht(double widht) {
            this.widht = widht;
        }

        public static int getCount() {
            return count;
        }

        public static void setCount(int count) {
            Restangle.count = count;
        }

        public void printInfo() {
            System.out.println("Площадь: " + area(widht, height) +
                    " Периметр: " + perimeter(widht, height) +
                    " Количество созданных обьектов: " + count);
        }
    }
}
