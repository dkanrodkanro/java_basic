package method.ex;

public class MethodEx3 {

    public static void main(String[] args) {

        int balance = 10000;
        balance = DepositProcess(balance, 1000);
        balance = WithdrawProcess(balance, 2000);
        System.out.println("최종 잔액: " + balance);

    }

    public static int DepositProcess(int balance, int depositAmount) {

        balance += depositAmount;
        System.out.println(depositAmount + "원을 입금하셨습니다. 현재 잔액: " + balance + "원");
        return balance;
    }

    public static int WithdrawProcess(int balance, int withdrawAmount) {

        if (balance >= withdrawAmount) {

            balance -= withdrawAmount;
            System.out.println(withdrawAmount + "원을 출금하셨습니다. 현재 잔액 " + balance + "원");
            return balance;
        } else {

            System.out.println(withdrawAmount + "원을 출금하려 했으나 잔액이 부족합니다.");
            return balance;
        }
    }
}
