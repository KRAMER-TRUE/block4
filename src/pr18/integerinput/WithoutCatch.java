package pr18.integerinput;

import java.util.Scanner;

public class WithoutCatch {
    public void exceptionDemo() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String input = scanner.next();
        int divisor = Integer.parseInt(input);
        System.out.println(2 / divisor);
    }

    public static void main(String[] args) {
        WithoutCatch demo = new WithoutCatch();
        demo.exceptionDemo();
    }
}
