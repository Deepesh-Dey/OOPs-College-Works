// Consider a student examination database system that prints the mark sheet of students.
// The class contains data to represent the student’s name and marks of six subjects.

// The marks should be between 0 to 50.
// If the marks are not in the specified range, raise a RangeException.
// Else, find the total marks and print the percentage of the student.

import java.util.Scanner;

// Custom Exception
class RangeException extends Exception {
    RangeException(String msg) {
        super(msg);
    }
}

class Student {
    String name;
    int[] marks = new int[6];

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public void process() throws RangeException {
        int total = 0;

        for (int m : marks) {
            if (m < 0 || m > 50) {
                throw new RangeException("Marks out of range (0-50)");
            }
            total += m;
        }

        double percentage = total / 6.0;

        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage);
    }
}

public class Q53 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] marks = new int[6];

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        for (int i = 0; i < 6; i++) {
            System.out.print("Enter marks: ");
            marks[i] = sc.nextInt();
        }

        Student s = new Student(name, marks);

        try {
            s.process();
        } catch (RangeException e) {
            System.out.println(e.getMessage());
        }
    }
}