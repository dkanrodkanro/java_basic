package method.ex;

public class MethodEx2 {

    public static void main(String[] args) {

        String message = "Hello, world!";
        int n1 = 3;
        int n2 = 5;
        int n3 = 7;
        ForLoop(message, n1);
        ForLoop(message, n2);
        ForLoop(message, n3);

    }

    public static void ForLoop(String message, int n) {

        for (int i = 0; i < n; i++) {

            System.out.println(message);
        }
    }
}
