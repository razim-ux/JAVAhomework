package hw36;

import java.util.Scanner;

public class Main75 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[8];
        int evenCount = 0, oddCount = 0;

        for (int i = 0; i < numbers.length; i++) {
            int number = scanner.nextInt();
            numbers[i]=number;
            if (number%2==0){
                 evenCount++;
            }else {
                 oddCount++;
            }
        }
        System.out.println(evenCount);
        System.out.println(oddCount);
    }
}
