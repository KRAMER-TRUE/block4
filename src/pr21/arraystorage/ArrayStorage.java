package pr21.arraystorage;

public class ArrayStorage<T> {
    private final T array;

    public ArrayStorage(T array) {
        this.array = array;
    }

    public T getArray() {
        return array;
    }

    public Object get(int index) {
        if (array instanceof Object[] values) {
            return values[index];
        }
        if (array instanceof int[] values) {
            return values[index];
        }
        if (array instanceof long[] values) {
            return values[index];
        }
        if (array instanceof double[] values) {
            return values[index];
        }
        if (array instanceof float[] values) {
            return values[index];
        }
        if (array instanceof short[] values) {
            return values[index];
        }
        if (array instanceof byte[] values) {
            return values[index];
        }
        if (array instanceof char[] values) {
            return values[index];
        }
        if (array instanceof boolean[] values) {
            return values[index];
        }
        throw new IllegalArgumentException("В хранилище должен быть массив.");
    }

    public static void main(String[] args) {
        int[] numbers = {5, 8, 13};
        long[] largeNumbers = {3000000000L, 4000000000L};
        String[] words = {"первый", "второй"};

        ArrayStorage<int[]> intStorage = new ArrayStorage<>(numbers);
        ArrayStorage<long[]> longStorage = new ArrayStorage<>(largeNumbers);
        ArrayStorage<String[]> stringStorage = new ArrayStorage<>(words);

        System.out.println(intStorage.getArray().length);
        System.out.println(longStorage.getArray().length);
        System.out.println(stringStorage.getArray().length);
    }
}
