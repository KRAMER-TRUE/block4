package pr20.classtypes;

public class ThreeValues<T, V, K> {
    private final T first;
    private final V second;
    private final K third;

    public ThreeValues(T first, V second, K third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public T getFirst() {
        return first;
    }

    public V getSecond() {
        return second;
    }

    public K getThird() {
        return third;
    }

    public void printClassNames() {
        System.out.println(first.getClass().getName());
        System.out.println(second.getClass().getName());
        System.out.println(third.getClass().getName());
    }

    public static void main(String[] args) {
        ThreeValues<String, Integer, Double> values = new ThreeValues<>("Java", 5, 2.5);
        System.out.println(values.getFirst());
        System.out.println(values.getSecond());
        System.out.println(values.getThird());
        values.printClassNames();
    }
}
