package hw36;

import java.util.Scanner;

public class Main96 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[8];
        int minIndex = 0, maxIndex = 0;

        for (int i = 0; i < numbers.length ; i++) {
            numbers[i] = scanner.nextInt();
        }
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < numbers[minIndex]){
                minIndex = i;
            }
            if (numbers[i] > numbers[maxIndex]){
                maxIndex = i;
            }
        }
        System.out.println(minIndex);
        System.out.println(maxIndex);
    }
}
