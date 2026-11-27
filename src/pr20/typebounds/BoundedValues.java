package pr20.typebounds;

import java.io.Serializable;
import pr20.classtypes.ThreeValues;

public class BoundedValues<T extends Comparable<T>, V extends Animal & Serializable, K>
        extends ThreeValues<T, V, K> {
    public BoundedValues(T first, V second, K third) {
        super(first, second, third);
    }

    public static void main(String[] args) {
        Dog dog = new Dog();
        BoundedValues<String, Dog, Object> values = new BoundedValues<>("Java", dog, new Object());
        values.printClassNames();
    }
}
