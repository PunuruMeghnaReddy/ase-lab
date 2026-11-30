
public class Main {

    public static int add(int a, int b) {
        return a + b;
    }
    public static int subtract(int a, int b) {
    return a - b;
}
    public static int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {

        assert add(10, 20) == 30 : "Addition test failed";
        assert multiply(5, 4) == 20 : "Multiplication test failed";

        System.out.println("Addition: " + add(10, 20));
        System.out.println("Multiplication: " + multiply(5, 4));
        System.out.println("Subtraction: " + subtract(20, 10));
        System.out.println("All tests passed!");
    }
}
