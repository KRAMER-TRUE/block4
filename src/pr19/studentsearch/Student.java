package pr19.studentsearch;

public class Student implements Comparable<Student> {
    private final String fullName;
    private final double gpa;

    public Student(String fullName, double gpa) throws EmptyStringException {
        String trimmedName = fullName.trim();
        if (trimmedName.isEmpty()) {
            throw new EmptyStringException("ФИО студента не может быть пустым.");
        }
        this.fullName = trimmedName;
        this.gpa = gpa;
    }

    public String getFullName() {
        return fullName;
    }

    @Override
    public int compareTo(Student other) {
        return Double.compare(other.gpa, gpa);
    }

    @Override
    public String toString() {
        return fullName + " — " + gpa;
    }
}
