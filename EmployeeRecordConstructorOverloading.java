package DAY_12;

class Employee {

    int empId;
    String empName;
    double salary;

    // Default Constructor
    Employee() {
        empId = 0;
        empName = "Not Assigned";
        salary = 0;
    }

    // Parameterized Constructor
    Employee(int id, String name, double sal) {
        empId = id;
        empName = name;
        salary = sal;
    }

    void display() {
        System.out.println("Employee ID   : " + empId);
        System.out.println("Employee Name : " + empName);
        System.out.println("Salary        : ₹" + salary);
    }
}

public class EmployeeRecordConstructorOverloading {

    public static void main(String[] args) {

        System.out.println("===== DEFAULT CONSTRUCTOR =====");
        Employee e1 = new Employee();
        e1.display();

        System.out.println("\n===== PARAMETERIZED CONSTRUCTOR =====");
        Employee e2 = new Employee(101, "Rahul", 50000);
        e2.display();
    }
}