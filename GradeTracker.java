/**
 * Creates sample students and prints their average marks.
 */
public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Ahmad Ali Shah", "24P-3075", new double[] {88, 92, 85}),
            new Student("Sara Khan", "24P-3076", new double[] {76, 81, 79}),
            new Student("Usman Ahmed", "24P-3077", new double[] {91, 87, 94})
        };

        for (Student student : students) {
            System.out.printf("Name: %s, Roll Number: %s, Average: %.2f%n",
                    student.getName(), student.getRollNumber(), student.average());
        }
    }
}
