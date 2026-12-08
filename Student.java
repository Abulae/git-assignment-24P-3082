public class Student {
    private final String name;
    private final String rollNumber;
    private final int[] marks;

    public Student(String name, String rollNumber, int... marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks.clone();
    }

    public String getName() {
        return name;
    }

    public double average() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return (double) total / marks.length;
    }
    public String grade() {
    double studentAverage = average();
    if (studentAverage >= 95) return "A";
    if (studentAverage >= 80) return "B";
    if (studentAverage >= 70) return "C";
    return "D";
}
}
