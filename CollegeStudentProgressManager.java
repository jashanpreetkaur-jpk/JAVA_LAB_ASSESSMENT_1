package DAY_14;

class Student {

    private int rollNo;
    private String name;
    private double percentage;

    public void setDetails(int rollNo, String name, double percentage) {
        this.rollNo = rollNo;
        this.name = name;
        this.percentage = percentage;
    }

    public void displayDetails() {

        System.out.println("===== STUDENT PROGRESS =====");
        System.out.println("Roll Number : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Percentage  : " + percentage + "%");

        if (percentage >= 40)
            System.out.println("Result      : PASS");
        else
            System.out.println("Result      : FAIL");
    }
}

public class CollegeStudentProgressManager {

    public static void main(String[] args) {

        Student s = new Student();

        s.setDetails(101, "Jashanpreet Kaur", 88.5);

        s.displayDetails();
    }
}