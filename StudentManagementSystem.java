
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    String department;

    Student(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("-------------------");
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(101, "Manish", "AI&DS"));
        students.add(new Student(102, "Arun", "CSE"));

        System.out.println("STUDENT MANAGEMENT SYSTEM");

        System.out.println("\nStudent Details:");

        for (Student s : students) {
            s.display();
        }

        System.out.print("Enter Student ID to Search: ");
        int searchId = sc.nextInt();

        boolean found = false;

        for (Student s : students) {
            if (s.id == searchId) {
                System.out.println("Student Found!");
                s.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }

        sc.close();
    }
}
