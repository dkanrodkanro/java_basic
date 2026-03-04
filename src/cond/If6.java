package cond;

public class If6 {

    public static void main(String[] args) {

        int price = 10000;
        int age = 10;
        int discount = 0;

        if (price >= 10000) {

            discount = discount + 1000;
            System.out.println("10000만원 이상 구매, 1000원 할인");

        } else if (age <= 10) {

            discount = discount + 1000;
            System.out.println("어린이 1000원 할인");
        }

        System.out.println("총 할인 금액: " + discount + "원");

        if (true) System.out.println("if문에서 실행됨.");
        // if문은 코드가 한 줄인 경우 {}을 없이 만들어도 정상 작동 된다.
        // 근데 그냥 중괄호 써라. 읽기 힘들다.

    }

}
