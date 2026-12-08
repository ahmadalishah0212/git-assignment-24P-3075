/**
 * Stores a student's identity and marks and calculates their average.
 */
public class Student {
    private final String name;
    private final String rollNumber;
    private final double[] marks;

    public Student(String name, String rollNumber, double[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public double average() {
        if (marks.length == 0) {
            return 0.0;
        }

        double total = 0.0;
        for (double mark : marks) {
            total += mark;
        }
        return total / marks.length;
    }
}
