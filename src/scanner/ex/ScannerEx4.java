package scanner.ex;

import java.util.Scanner;

public class ScannerEx4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("구구단의 단 수를 입력해주세요: ");
        int dan = sc.nextInt();
        int num = 1;

        System.out.println(dan + "단의 구구단:");

        while (num <= 9) {
            System.out.println(dan + " x " + num + " = " + dan * num);
            num++;
        }
    }
}
