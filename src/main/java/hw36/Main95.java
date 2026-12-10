package hw36;

import java.util.Scanner;

public class Main95 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[10];
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
        }
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
            System.out.println(numbers[i]);
        }
        System.out.println(sum);
    }
}
