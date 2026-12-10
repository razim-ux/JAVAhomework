package hw37;

public class Main4 {
    public static void main(String[] args) {
        System.out.println(Calculator.add(5,5));
        System.out.println(Calculator.add(5.0, 6.0));
        System.out.println(Calculator.add(3, 5, 2));
    }

    public static class Calculator {


        public static int add(int a, int b) {
            return a + b;
        }

        public static double add(double a, double b) {
            return a + b;
        }

        public static int add(int a, int b, int c) {
            return a + b + c;
        }
    }
}
