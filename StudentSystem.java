import java.util.Scanner;

class Student {
    String name;
    int age;
    double marks;

    Student(String name, int age, double marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }
}

public class StudentSystem {

    // Method to calculate average (UNIT TEST TARGET)
    static double calculateAverage(Student[] students) {
        double total = 0;
        for (Student s : students) {
            total += s.marks;
        }
        return total / students.length;
    }

    // Simple test method
    static void testAverage() {
        Student[] testStudents = {
                new Student("A", 20, 80),
                new Student("B", 21, 90),
                new Student("C", 22, 100)
        };

        double result = calculateAverage(testStudents);

        if (result == 90.0) {
            System.out.println("TEST PASSED ✅");
        } else {
            System.out.println("TEST FAILED ❌");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[3];

        for (int i = 0; i < students.length; i++) {
            System.out.print("Name: ");
            String name = sc.next();

            System.out.print("Age: ");
            int age = sc.nextInt();

            System.out.print("Marks: ");
            double marks = sc.nextDouble();

            students[i] = new Student(name, age, marks);
        }

        double avg = calculateAverage(students);

        System.out.println("\nName\tAge\tMarks");
        for (Student s : students) {
            System.out.println(s.name + "\t" + s.age + "\t" + s.marks);
        }

        System.out.println("\nAverage Marks: " + avg);

        // Run testing
        System.out.println("\nRunning Test...");
        testAverage();

        sc.close();
    }
}
