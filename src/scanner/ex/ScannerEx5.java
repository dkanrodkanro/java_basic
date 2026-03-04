package scanner.ex;

import java.util.Scanner;

public class ScannerEx5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("첫 번째 숫자를 입력하세요:");
        int num1 = sc.nextInt();

        System.out.print("두 번째 숫자를 입력하세요:");
        int num2 = sc.nextInt();

        if (num1 > num2) {

            while (num2 <= num1) {

                System.out.print(num2++);

                if (num2 > num1) break;

                System.out.print(", ");
            }
        } else if (num2 > num1) {

            while (num1 <= num2) {

                System.out.print(num1++);

                if (num1 > num2) break;

                System.out.print(", ");
            }
        } else {

            System.out.println("둘 다 같은 숫자입니다.");
        }
        /*
        강사의 정답
        이 코드는 두 수가 같을 경우의 예외 처리를 안 했다. 하지만 난 했다.
        num1이 num2보다 큰 경우 두 수를 교환한다.
        if (num1 > num2) {

            int temp = num1;
            num1 = num2;
            num2 = temp;
        }

        for (int i = num1; i <= num2; i++) {

            System.out.print(i);

            if (i != num2) {
                System.out.println(", ");
            }
        }
         */
    }
}
