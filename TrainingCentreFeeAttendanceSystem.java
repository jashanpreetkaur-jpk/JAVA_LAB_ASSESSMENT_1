package DAY_14;

class TrainingCentre {

    private String studentName;
    private double feePaid;
    private int attendance;

    public void setRecord(String studentName, double feePaid, int attendance) {
        this.studentName = studentName;
        this.feePaid = feePaid;
        this.attendance = attendance;
    }

    public void displayRecord() {

        System.out.println("===== TRAINING CENTRE RECORD =====");
        System.out.println("Student Name : " + studentName);
        System.out.println("Fee Paid     : ₹" + feePaid);
        System.out.println("Attendance   : " + attendance + "%");

        if (attendance >= 75)
            System.out.println("Status       : Eligible for Certificate");
        else
            System.out.println("Status       : Attendance Short");
    }
}

public class TrainingCentreFeeAttendanceSystem {

    public static void main(String[] args) {

        TrainingCentre student = new TrainingCentre();

        student.setRecord("Jashanpreet Kaur", 15000, 92);

        student.displayRecord();
    }
}