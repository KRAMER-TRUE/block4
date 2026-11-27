package pr18.checkedexception;

import java.util.Scanner;

public class ThrowsDemo {
    public void getKey() throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a key: ");
        String key = scanner.nextLine();
        printDetails(key);
    }

    public void printDetails(String key) throws Exception {
        String message = getDetails(key);
        System.out.println(message);
    }

    private String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        try {
            demo.getKey();
        } catch (Exception exception) {
            System.out.println(exception.getMessage());
        }
    }
}
