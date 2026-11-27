package pr18.zerodivision;

public class IntegerDivision {
    public void exceptionDemo() {
        System.out.println(2 / 0);
    }

    public static void main(String[] args) {
        IntegerDivision demo = new IntegerDivision();
        demo.exceptionDemo();
    }
}
