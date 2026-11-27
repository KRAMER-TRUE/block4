package pr20.minmax;

public class MinMax<T extends Comparable<T>> {
    private final T[] values;

    public MinMax(T[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("Массив должен содержать хотя бы один элемент.");
        }
        this.values = values;
    }

    public T min() {
        T minimum = values[0];
        for (int index = 1; index < values.length; index++) {
            if (values[index].compareTo(minimum) < 0) {
                minimum = values[index];
            }
        }
        return minimum;
    }

    public T max() {
        T maximum = values[0];
        for (int index = 1; index < values.length; index++) {
            if (values[index].compareTo(maximum) > 0) {
                maximum = values[index];
            }
        }
        return maximum;
    }

    public static void main(String[] args) {
        Integer[] numbers = {5, -3, 12, 4, 12};
        MinMax<Integer> minMax = new MinMax<>(numbers);
        System.out.println("Минимум = " + minMax.min());
        System.out.println("Максимум = " + minMax.max());
    }
}
