package pr18.messagechain;

public class UncaughtNullKey {
    public void printMessage(String key) {
        String message = getDetails(key);
        System.out.println(message);
    }

    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        UncaughtNullKey demo = new UncaughtNullKey();
        demo.printMessage("student");
        demo.printMessage(null);
    }
}
