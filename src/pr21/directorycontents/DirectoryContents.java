package pr21.directorycontents;

import java.io.File;
import java.util.ArrayList;

public class DirectoryContents {
    public static void printFirstFive(String path) {
        File directory = new File(path);
        String[] names = directory.list();
        if (names == null) {
            System.out.println("Не удалось прочитать каталог.");
            return;
        }

        ArrayList<String> entries = new ArrayList<>();
        for (String name : names) {
            entries.add(name);
        }

        for (int index = 0; index < entries.size() && index < 5; index++) {
            System.out.println(entries.get(index));
        }
    }

    public static void main(String[] args) {
        String path = ".";
        if (args.length > 0) {
            path = args[0];
        }
        printFirstFive(path);
    }
}
