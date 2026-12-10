package hw36;

import java.util.Scanner;

public class Main97 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[12];
        int count = 0;

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
            if (numbers[i] > 5){
                count++;
            }
        }
        System.out.println(count);
    }
}
