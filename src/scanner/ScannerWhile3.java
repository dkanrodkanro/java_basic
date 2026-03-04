package scanner;

import java.util.Scanner;

public class ScannerWhile3 {

    public static void main(String[] args) {

        System.out.println("정수를 입력받아 합계를 출력하는 프로그램입니다.");
        System.out.println("0을 입력하면 프로그램은 그 즉시 종료되고, 그 때까지 입력받은 모든 정수의 합을 출력합니다.");

        Scanner sc = new Scanner(System.in);
        int sum = 0;

        while (true) {

            System.out.print("정수를 입력하세요: ");
            int num = sc.nextInt();
            sum += num;

            if (num == 0) {

                System.out.println("입력받은 정수의 합계는 " + sum + "입니다.");
                System.out.println("프로그램을 종료합니다.");
                break;
            }
        }
    }
}
