
//package hem;

public class simple {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        simple obj = new simple();

        System.out.println("Addition: " + obj.add(10, 20));
        System.out.println("Subtraction: " + obj.subtract(20, 10));
        System.out.println("Multiplication: " + obj.multiply(5, 4));
    }
}
