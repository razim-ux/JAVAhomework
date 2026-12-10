package hw36;

import java.util.Scanner;

public class Main73 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [] numbers = new int[6];
        int sum = 0;
        double average;
        for (int i = 0; i < numbers.length; i++) {
            int number = scanner.nextInt();
            numbers[i] = number;
        }
        for (int i = 0; i <numbers.length ; i++) {
            sum+=numbers[i];
        }
        average = sum/6.0;
        System.out.println(sum);
        System.out.println(average);
    }
}
