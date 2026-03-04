package loop;

public class DoWhile2 {

    public static void main(String[] args) {

        int i = 10;

        do { // i는 3보다 크니까 조건은 무조건 거짓임

            System.out.println("현재 숫자는 " + i);
            i++;

        } while (i < 3);

    }

}
