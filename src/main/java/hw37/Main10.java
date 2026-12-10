package hw37;

import java.util.ArrayList;

public class Main10 {
    public static void main(String[] args) {
        IntList list = new IntList();
        list.add(10);
        list.add(5);
        list.add(20);
        list.add(105);
        list.add(5);
        list.add(1006);
        System.out.println("Количество чётных чисел: " + list.countEven());
        System.out.println("Минимальное значение: " + list.min());
        list.printAll();
    }

    public static class IntList {
        ArrayList<Integer> numbers;

        public IntList() {
            numbers = new ArrayList<>();
        }


        public void add(int x) {
            numbers.add(x);
        }

        public int countEven() {
            int count = 0;
            for (int number : numbers) {
                if (number % 2 == 0) {
                    count++;
                }
            }
            return count;
        }

        public int min() {
            if (numbers.isEmpty()) {
                return 0;
            }
            int minValue = numbers.get(0);
            for (int number : numbers) {
                if (minValue > number) {
                    minValue = number;
                }
            }
            return minValue;
        }

        public void printAll() {
            System.out.println("Все числа в списке: ");
            for (int number : numbers) {
                System.out.println(number);
            }
        }
    }
}
