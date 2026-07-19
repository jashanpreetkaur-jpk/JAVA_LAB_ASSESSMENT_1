package DAY_12;

class Course {

    int courseId;
    String courseName;
    int duration;

    Course() {
        courseId = 0;
        courseName = "NA";
        duration = 0;
    }

    Course(int id, String name, int d) {
        courseId = id;
        courseName = name;
        duration = d;
    }

    void display() {
        System.out.println("Course ID   : " + courseId);
        System.out.println("Course Name : " + courseName);
        System.out.println("Duration    : " + duration + " Months");
    }
}

public class CourseEnrollmentRecord {

    public static void main(String[] args) {

        Course c1 = new Course();

        Course c2 = new Course(501, "Java Programming", 6);

        System.out.println("===== COURSE 1 =====");
        c1.display();

        System.out.println("\n===== COURSE 2 =====");
        c2.display();
    }
}