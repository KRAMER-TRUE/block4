package pr21.arrayelement;

import pr21.arraystorage.ArrayStorage;

public class ArrayElement {
    public static void main(String[] args) {
        int[] numbers = {5, 8, 13};
        long[] largeNumbers = {3000000000L, 4000000000L};
        String[] words = {"первый", "второй"};

        ArrayStorage<int[]> intStorage = new ArrayStorage<>(numbers);
        ArrayStorage<long[]> longStorage = new ArrayStorage<>(largeNumbers);
        ArrayStorage<String[]> stringStorage = new ArrayStorage<>(words);

        System.out.println(intStorage.get(1));
        System.out.println(longStorage.get(1));
        System.out.println(stringStorage.get(1));
    }
}
