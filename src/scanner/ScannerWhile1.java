package scanner;

import java.util.Scanner;

public class ScannerWhile1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("문자열을 입력하세요(exit를 입력하면 프로그램이 종료됩니다.): ");
            String str = sc.nextLine();

            if (str.equals("exit")) {

                System.out.println("프로그램을 종료합니다.");
                break;
            }

            System.out.println(str);
        }
    }
}
