package array.ex;

import java.util.Scanner;

public class ArrayEx6 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("입력받을 숫자의 개수를 입력하세요:");
        int number = input.nextInt();

        System.out.println(number + "개의 정수를 입력하세요.");
        int[] numbers = new int[number];

        for (int i = 0; i < numbers.length; i++) {

            numbers[i] = input.nextInt();
        }

        int min = numbers[0];
        int max = numbers[0];

        for (int i : numbers) {
            if (i < min) min = i;
            if (i > max) max = i;
        }

        System.out.println("가장 작은 정수: " + min);
        System.out.println("가장 큰 정수: " + max);
    }
}
