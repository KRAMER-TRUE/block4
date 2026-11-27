package pr18.retrykey;

import java.util.Scanner;

public class ThrowsDemo {
    public void getKey() {
        Scanner scanner = new Scanner(System.in);

        for (int attempt = 0; attempt < 2; attempt++) {
            System.out.print("Enter a key: ");
            String key = scanner.nextLine();
            try {
                printDetails(key);
                return;
            } catch (Exception exception) {
                System.out.println(exception.getMessage());
            }
        }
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
        demo.getKey();
    }
}
