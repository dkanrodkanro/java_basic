package method.ex;

import java.util.Scanner;

public class MethodEx4 {

    public static void main(String[] args) {

        System.out.println("--------------------------------------");
        System.out.println("1. 입금 | 2. 출금 | 3. 잔액 확인 | 4. 종료");
        System.out.println("--------------------------------------");

        Scanner Input = new Scanner(System.in);
        int balance = 0;

        while(true) {

            System.out.print("선택: ");
            int menu = Input.nextInt();
            Input.nextLine();

            if (menu == 1) {

                System.out.print("입금액을 입력하세요: ");
                int deposit = Input.nextInt();
                balance = DepositProcess(balance, deposit);

            } else if (menu == 2) {

                System.out.print("출금액을 입력하세요: ");
                int withdraw = Input.nextInt();
                balance = WithdrawProcess(balance, withdraw);
            } else if (menu == 3) {

                System.out.println("현재 잔액: " + balance);
            } else if (menu == 4) {

                System.out.println("시스템을 종료합니다.");
                break;
            } else {

                System.out.println("잘못된 입력입니다.");
            }
        }
    }

    public static int DepositProcess(int balance, int deposit) {

        balance += deposit;
        System.out.println(deposit + "원을 입금하셨습니다. 현재 잔액: " + balance + "원");
        return balance;
    }

    public static int WithdrawProcess(int balance, int withdraw) {

        if (balance >= withdraw) {

            balance -= withdraw;
            System.out.println(withdraw + "원을 출금하셨습니다. 현재 잔액: " + balance + "원");
            return balance;
        } else {

            System.out.println(withdraw + "원을 출금하려 했으나 잔액이 부족합니다.");
            return balance;
        }
    }
}
