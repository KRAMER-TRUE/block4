package pr18.zerodivision;

public class FloatingPointDivision {
    public void exceptionDemo() {
        System.out.println(2.0 / 0.0);
    }

    public static void main(String[] args) {
        FloatingPointDivision demo = new FloatingPointDivision();
        demo.exceptionDemo();
    }
}
