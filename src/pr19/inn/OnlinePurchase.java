package pr19.inn;

import java.util.Scanner;

public class OnlinePurchase {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите ФИО покупателя: ");
            String fullName = scanner.nextLine().trim();
            System.out.print("Введите ИНН: ");
            String inn = scanner.nextLine().trim();

            checkInn(fullName, inn);
            System.out.println("Заказ оформлен.");
        } catch (InvalidInnException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static void checkInn(String fullName, String inn) throws InvalidInnException {
        if (inn.length() != 12) {
            throw new InvalidInnException("ИНН должен содержать 12 цифр.");
        }

        for (int i = 0; i < inn.length(); i++) {
            char symbol = inn.charAt(i);
            if (symbol < '0' || symbol > '9') {
                throw new InvalidInnException("ИНН должен состоять только из цифр.");
            }
        }

        int[] firstWeights = {7, 2, 4, 10, 3, 5, 9, 4, 6, 8};
        int[] secondWeights = {3, 7, 2, 4, 10, 3, 5, 9, 4, 6, 8};
        int firstDigit = controlDigit(inn, firstWeights);
        int secondDigit = controlDigit(inn, secondWeights);
        int enteredFirstDigit = inn.charAt(10) - '0';
        int enteredSecondDigit = inn.charAt(11) - '0';
        if (firstDigit != enteredFirstDigit || secondDigit != enteredSecondDigit) {
            throw new InvalidInnException("Неверные контрольные цифры ИНН.");
        }

        String demoName = "Примеров Учебный Тестович";
        String demoInn = "000000000184";
        if (!demoName.equalsIgnoreCase(fullName) || !demoInn.equals(inn)) {
            throw new InvalidInnException("Пара ФИО и ИНН отсутствует в учебных данных.");
        }
    }

    private static int controlDigit(String inn, int[] weights) {
        int sum = 0;
        for (int i = 0; i < weights.length; i++) {
            int digit = inn.charAt(i) - '0';
            sum += digit * weights[i];
        }
        int remainder = sum % 11;
        return remainder % 10;
    }
}
