package DAY_11;

import java.util.Scanner;

class Student {

    int rollNo;
    String name;
    String course;
    double cgpa;

    void input(Scanner sc) {

        System.out.print("Enter Roll Number: ");
        rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Course: ");
        course = sc.nextLine();

        System.out.print("Enter CGPA: ");
        cgpa = sc.nextDouble();
    }

    void display() {

        System.out.println("\n===== STUDENT PROFILE =====");
        System.out.println("Roll Number : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Course      : " + course);
        System.out.println("CGPA        : " + cgpa);
    }
}

public class StudentAcademicProfile {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        s.input(sc);
        s.display();

        sc.close();
    }
}