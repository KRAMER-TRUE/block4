package pr20.calculator;

public class Calculator {
    public static <A extends Number, B extends Number> double sum(A first, B second) {
        return first.doubleValue() + second.doubleValue();
    }

    public static <A extends Number, B extends Number> double multiply(A first, B second) {
        return first.doubleValue() * second.doubleValue();
    }

    public static <A extends Number, B extends Number> double divide(A first, B second) {
        double divisor = second.doubleValue();
        if (divisor == 0) {
            throw new ArithmeticException("Делить на ноль нельзя.");
        }
        return first.doubleValue() / divisor;
    }

    public static <A extends Number, B extends Number> double subtraction(A first, B second) {
        return first.doubleValue() - second.doubleValue();
    }

    public static void main(String[] args) {
        Integer first = 10;
        Double second = 2.5;
        System.out.println("Сумма = " + sum(first, second));
        System.out.println("Произведение = " + multiply(first, second));
        System.out.println("Частное = " + divide(first, second));
        System.out.println("Разность = " + subtraction(first, second));
    }
}
