package hw38;

public class Task7 {
    public static void main(String[] args) {
        Printer printer = new Printer();

        printer.print(5);
        printer.print(5.0);
        printer.print("Значение");
        printer.print(5, 10);
    }

    public static class Printer {


        void print(int value) {
            System.out.println("Вызван метод print с параметром (int) " + value);
        }

        void print(double value) {
            System.out.println("Вызван метод print с параметром (double) value " + value);
        }

        void print(String value) {
            System.out.println("Вызван метод print с параметром (String) value " + value);
        }

        void print(int a, int b) {
            System.out.println("Вызван метод print с параметром (int,int) " + a + " и " + b);
        }
    }
}
