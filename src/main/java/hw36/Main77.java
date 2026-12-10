package hw36;

import java.util.Scanner;

public class Main77 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[6];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
        }
        int[] reversedNumbers = new int[6];
        for (int i = numbers.length - 1; i >= 0; i--) {
            reversedNumbers[numbers.length - 1 - i] = numbers[i];
        }
        for (int i = 0; i < reversedNumbers.length; i++) {
            System.out.println(reversedNumbers[i]);
        }
    }
}

