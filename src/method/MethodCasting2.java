package method;

public class MethodCasting2 {

    public static void main(String[] args) {

        int number = 100;
        printNumber(number); // int -> double 작은 타입에서 큰 타입으로는 자동 형변환 함
    }

    public static void printNumber(double n) {

        System.out.println("숫자: " + n);
    }
}
