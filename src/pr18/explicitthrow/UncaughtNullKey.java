package pr18.explicitthrow;

public class UncaughtNullKey {
    public void getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
    }

    public static void main(String[] args) {
        UncaughtNullKey demo = new UncaughtNullKey();
        demo.getDetails(null);
    }
}
