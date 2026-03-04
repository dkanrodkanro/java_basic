package operator;

public class Comp2 {

    public static void main(String[] args) {

        String str1 = "문자열1";
        String str2 = "문자열2";

        boolean result1 = "hello".equals("hello"); // 문자열 리터럴끼리 비교
        boolean result2 = str1.equals("문자열1"); // 문자열 변수랑 문자열 리터럴을 비교
        boolean result3 = str1.equals(str2); // 문자열 변수끼리 비교

        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);

        // System.out.println("hello" == "hello"); 이게 지금은 값이 정상적으로 나오는데
        // 특정한 경우에 안 나오는 경우가 있음. 그래서 쓰면 안 됨.

    }

}
