package hw36;

import java.util.Scanner;

public class Main76 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[6];

        for (int i = 0; i <numbers.length ; i++) {
            numbers[i] = scanner.nextInt();
            if (numbers[i]<0){
                numbers[i] = 0;
            }
        }
        for (int i = 0; i < numbers.length ; i++) {
            System.out.print(numbers[i] + " ");

        }
    }
}
