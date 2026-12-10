package hw36;

import java.util.Scanner;

public class Main74 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [] numbers = new int[7];

        for (int i = 0; i<numbers.length ; i++) {
            int number = scanner.nextInt();
            numbers[i]= number;
        }
        int min = numbers[0];
        int max = numbers[0];
        for (int i = 0; i >= numbers.length; i++) {
            if (min>numbers[i]){
                min=numbers[i];
            }if (max<numbers[i]){
                max= numbers[i];
            }
            System.out.println(min);
            System.out.println(max);
        }

    }
}
