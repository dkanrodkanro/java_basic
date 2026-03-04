package casting;

public class Casting3 {

    public static void main(String[] args) {

        long maxIntValue = 2147483647; // int최고값
        long maxIntOver = 2147483648L; // int최고값 + 1(int 초과)
        int intValue;

        intValue = (int) maxIntValue; // 형변환
        System.out.println("maxIntValue casting = " + intValue);

        intValue = (int) maxIntOver; // 형변환
        System.out.println("maxIntValue casting = " + intValue);
        // 자료형이 가진 범위를 넘어서서 표현하게 되면 전혀 다른 숫자가 나오는데 이것을 오버플로우라고 한다.
        // 보통 오버플로우가 발생하면 마치 시계가 한바퀴 돈 것처럼 처음부터 다시 시작한다.
    }
}
