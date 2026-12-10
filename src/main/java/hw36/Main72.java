package hw36;

import java.util.Scanner;

public class Main72 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       int [] numbers = new int[5];
        for (int i = 0; i < numbers.length; i++) {
            int number = scanner.nextInt();
            numbers[i] = number;
        }
        for (int i = numbers.length - 1; i >=0 ; i--) {
            System.out.println(numbers[i]);
        }
    }
}
