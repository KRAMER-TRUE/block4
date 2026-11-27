package pr18.finallyblock;

import java.util.Scanner;

public class Exception2 {
    public void exceptionDemo() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String input = scanner.next();

        try {
            int divisor = Integer.parseInt(input);
            System.out.println(2 / divisor);
        } catch (NumberFormatException exception) {
            System.out.println("Input is not an integer");
        } catch (ArithmeticException exception) {
            System.out.println("Attempted division by zero");
        } finally {
            System.out.println("Division attempt finished");
        }
    }

    public static void main(String[] args) {
        Exception2 demo = new Exception2();
        demo.exceptionDemo();
    }
}
