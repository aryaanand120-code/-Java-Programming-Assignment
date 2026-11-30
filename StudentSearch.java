
import java.util.Scanner;

class Student {

    int id;
    String name;

    // Constructor
    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class StudentSearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating an array of student objects
        Student[] students = {
            new Student(1, "Rajesh"),
            new Student(2, "Rahul"),
            new Student(3, "Sruthi")
        };

        System.out.print("Enter student ID: ");
        int searchId = sc.nextInt();

        boolean found = false;

        // Searching for the student
        for (int i = 0; i < students.length; i++) {

            if (students[i].id == searchId) {

                System.out.println("Student Name: " + students[i].name);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found");
        }

        sc.close();
    }
}
