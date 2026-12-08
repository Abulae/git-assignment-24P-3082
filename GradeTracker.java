public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Amina", "24P-1001", 85, 90, 88),
            new Student("Bilal", "24P-1002", 72, 78, 75),
            new Student("Sara", "24P-1003", 91, 94, 89)
        };

        for (Student student : students) {
            System.out.printf("%s average: %.2f%n",
                    student.getName(), student.average());
        }
    }
}
