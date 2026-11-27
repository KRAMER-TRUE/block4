package pr19.studentsearch;

public class LabClass {
    private final Comparable<Student>[] students;

    public LabClass(Student[] students) {
        this.students = students;
    }

    public void sortByGpa() {
        quicksort(0, students.length - 1);
    }

    private void quicksort(int left, int right) {
        if (left >= right) {
            return;
        }

        int middle = left + (right - left) / 2;
        Student pivot = (Student) students[middle];
        int i = left;
        int j = right;
        while (i <= j) {
            while (students[i].compareTo(pivot) < 0) {
                i++;
            }
            while (students[j].compareTo(pivot) > 0) {
                j--;
            }
            if (i <= j) {
                Comparable<Student> temporary = students[i];
                students[i] = students[j];
                students[j] = temporary;
                i++;
                j--;
            }
        }
        quicksort(left, j);
        quicksort(i, right);
    }

    public Student findByFullName(String fullName) throws EmptyStringException, StudentNotFoundException {
        String searchName = fullName.trim();
        if (searchName.isEmpty()) {
            throw new EmptyStringException("Введите ФИО студента для поиска.");
        }

        for (Comparable<Student> reference : students) {
            Student student = (Student) reference;
            if (student.getFullName().equalsIgnoreCase(searchName)) {
                return student;
            }
        }
        throw new StudentNotFoundException("Студент с ФИО «" + searchName + "» не найден.");
    }
}
