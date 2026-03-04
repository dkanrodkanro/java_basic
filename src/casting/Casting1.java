package casting;

public class Casting1 {

    public static void main(String[] args) {

        // 범위가 작은 타입에서 큰 타입으로 형변환 가능, 반대는 앞에 (int) 같은 것들을 써줘야 한다.
        int intValue = 10;
        long longValue;
        double doubleValue;

        longValue = intValue; // int -> long으로 형변환(캐스팅) 가능
        System.out.println("longValue = " + longValue);

        doubleValue = intValue; // int -> double로 형변환(캐스팅) 가능.
        System.out.println("doubleValue = " + doubleValue);

        doubleValue = 20L; // long -> double로 형변환 가능.
        System.out.println("doubleValue2 = " + doubleValue);
    }
}
