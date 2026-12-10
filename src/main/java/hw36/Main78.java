package hw36;

import java.util.Scanner;

public class Main78 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];
        int result = -1;
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
        }
        System.out.println("Введите искомое число");
        int target = scanner.nextInt();
        for (int i = 0; i < numbers.length - 1; i++) {
            if(target == numbers[i]){
                result = i;
                break;
            }
        }
        System.out.println(" Индекс" + result);
    }
}
