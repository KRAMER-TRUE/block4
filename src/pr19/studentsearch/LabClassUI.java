package pr19.studentsearch;

import java.util.Scanner;

public class LabClassUI {
    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            Student[] students = {
                    new Student("Крылова Анна Сергеевна", 91),
                    new Student("Белов Иван Петрович", 84),
                    new Student("Соколова Ольга Игоревна", 96)
            };
            LabClass labClass = new LabClass(students);

            while (true) {
                System.out.println("1 — сортировать по среднему баллу");
                System.out.println("2 — найти студента по ФИО");
                System.out.println("0 — выйти");
                String choice = scanner.nextLine().trim();

                if (choice.equals("1")) {
                    labClass.sortByGpa();
                    for (Student student : students) {
                        System.out.println(student);
                    }
                } else if (choice.equals("2")) {
                    System.out.print("Введите ФИО студента: ");
                    try {
                        Student student = labClass.findByFullName(scanner.nextLine());
                        System.out.println(student);
                    } catch (StudentNotFoundException | EmptyStringException exception) {
                        System.out.println(exception.getMessage());
                    }
                } else if (choice.equals("0")) {
                    break;
                } else {
                    System.out.println("Выберите 1, 2 или 0.");
                }
            }
        } catch (EmptyStringException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
