package casting;

public class Casting2 {

    public static void main(String[] args) {

        double doubleValue = 1.5;
        int intValue;

        // intValue = doubleValue; 데이터 손실이 발생할 수 있다고 컴파일 오류가 발생함.
        intValue = (int) doubleValue; // 큰 타입을 작은 타입으로 형변환 할 때는 이렇게 큰 타입 앞에
        // ()를 놓고 그 안에 형변환할 작은 타입을 명시해줘야 한다.
        // 이게 달러 거래 프로그램이라고 치면 1.5달러를 int로 변환하면 0.5달러가 그냥 날아가버린다.
        // 이러면 안되니까 제약을 걸어놨다.
        System.out.println("intValue = " + intValue);
        // 캐스팅을 한다고 해서 캐스팅의 대상이 되는 변수의 값이 바뀌는게 아니다. 위의 경우를 예시를 들면
        // doubleValue의 형이 int가 되고, 값이 1이 되는게 아니다.
        // 그냥 intValue가 doubleValue의 값을 가져와서 형변환을 한 다음에 저장하는거다.
        System.out.println(10.5);
        System.out.println((int) 10.5);

        int z = (int) 10.5;
        System.out.println(z);
    }
}
