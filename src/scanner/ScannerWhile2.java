package scanner;

import java.util.Scanner;

public class ScannerWhile2 {

    public static void main(String[] args) {

        System.out.println("첫 번째 입력된 숫자와 두 번째 입력된 숫자를 반복하는 프로그램");
        System.out.println("둘 다 0을 입력하면 종료됩니다.");

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("첫 번째 숫자를 입력하세요: ");
            int num1 = sc.nextInt();

            System.out.print("두 번째 숫자를 입력하세요: ");
            int num2 = sc.nextInt();

            if (num1 == 0 && num2 == 0) {

                System.out.println("입력된 숫자가 모두 0 입니다. 프로그램을 종료합니다.");
                break;
            }

            int sum = num1 + num2;
            System.out.println("두 숫자의 합: " + sum);
        }
    }
}
