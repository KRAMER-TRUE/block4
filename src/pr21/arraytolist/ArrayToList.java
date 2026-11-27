package pr21.arraytolist;

import java.util.ArrayList;

public class ArrayToList {
    public static <T> ArrayList<T> toList(T[] array) {
        ArrayList<T> list = new ArrayList<>();
        for (T element : array) {
            list.add(element);
        }
        return list;
    }

    public static void main(String[] args) {
        String[] words = {"один", "два", "три"};
        Integer[] numbers = {55, 66};

        ArrayList<String> wordList = toList(words);
        ArrayList<Integer> numberList = toList(numbers);

        System.out.println(wordList);
        System.out.println(numberList);
    }
}
