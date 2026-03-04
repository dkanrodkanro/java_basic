package method;

public class MethodCasting1 {

    public static void main(String[] args) {

        double number = 1.5;
        // printNumber(number); 더블 변수를 인트 파라미터에 넣으려고 하면 컴파일 오류남
        printNumber((int) number); // 명시적 형변환
    }

    public static void printNumber(int n) {

        System.out.println("숫자: " + n);
    }
}
