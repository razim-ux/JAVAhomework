package hw37;

public class Main101 {
    public static void main(String[] args) {
        Car car = new Car("BMW", 3, 5000000);
        car.printInfo();
    }

    public static class Car {
        String brand;
        int year;
        double price;

        public Car(String brand, int year, double price) {
            this.brand = brand;
            this.year = year;
            this.price = price;
        }

        public void printInfo() {
            System.out.println(toString());
        }

        @Override
        public String toString() {
            return "Car{" +
                    "brand='" + brand + '\'' +
                    ", year=" + year +
                    ", price=" + price +
                    '}';
        }
    }
}
