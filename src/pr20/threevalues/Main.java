package pr20.threevalues;

import pr20.classtypes.ThreeValues;

public class Main {
    public static void main(String[] args) {
        ThreeValues<String, Integer, Double> values = new ThreeValues<>("Java", 5, 2.5);
        System.out.println(values.getFirst());
    }
}
