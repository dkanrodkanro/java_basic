package scanner.ex;

import java.util.Scanner;

public class ScannerWhileEx1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("이름을 입력하세요 (종료를 입력하면 종료): ");
            String name = sc.nextLine();

            if (name.equals("종료")) {

                System.out.println("프로그램을 종료합니다.");
                break;
            }

            System.out.print("나이를 입력하세요: ");
            int age = sc.nextInt();
            // nextInt는 정수만 가져감 그래서 엔터를 치면 \n이 입력되는데 10을 치고 엔터를 누르면
            // 10\n이 된다. 그런데 nextInt는 10만 가져가니까 \n이 남아버림. 이러면 문제가 while로 다시 처음부터
            // 실행할 때 nextLine이 남아있는 \n을 읽어서 "", 빈문자를 name에 집어넣어버림. 그래서 이걸 방지하기 위해
            // 아래 코드를 작성해서 \n을 없애줌
            sc.nextLine();

            System.out.println("입력한 이름: " + name + ", 나이: " + age);
        }
    }
}