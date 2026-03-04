package method;

public class MethodValue3 {

    public static void main(String[] args) {

        int num1 = 5;
        System.out.println("changeNumber 호출 전, number: " + num1);
        changeNumber(num1);
        System.out.println("changeNumber 호출 후, number: " + num1);
    }

    public static int changeNumber(int number) {

        number *= 2;
        return number;
    }
}
