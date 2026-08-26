class Employee {

    int employeeId;
    String employeeName;
    String department;
    double salary;

    // Default constructor
    Employee() {
        employeeId = 101;
        employeeName = "N. Mounika";
        department = "CSE";
        salary = 30000;
    }

    // Parameterized constructor
    Employee(int employeeId, String employeeName, String department, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Department    : " + department);
        System.out.println("Salary        : " + salary);
        System.out.println();
    }
}

public class Task2_Constructors {

    public static void main(String[] args) {

        // Object using default constructor
        Employee e1 = new Employee();

        // Object using parameterized constructor
        Employee e2 = new Employee(102, "Priya", "ECE", 35000);

        System.out.println("----- Employee 1 (Default Constructor) -----");
        e1.display();

        System.out.println("----- Employee 2 (Parameterized Constructor) -----");
        e2.display();
    }
}