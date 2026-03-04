package scope;

public class Scope2 {

    public static void main(String[] args) {

        int m = 10;

        for (int i = 0; i < 2; i++) { // i는 for문 블록 내에서만 생존 가능

            System.out.println("if m = " + m);
            System.out.println("if i = " + i);
        } // i 생존 종료

        // System.out.println("main i = " + i); 선언된 코드 블록을 벗어난 변수를 쓰면 오류남
        System.out.println("main m = " + m);
    }
}
