
class Employee {

    // Instance variables
    int employeeId;
    String name;
    double salary;

    // Static variables
    static int nextId = 1001;
    static int employeeCount = 0;

    // Constructor
    Employee(String name, double salary) {

        this.employeeId = nextId++;
        this.name = name;
        this.salary = salary;

        employeeCount++;
    }

    // Display employee details
    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }

    // Static method
    static void displayCount() {
        System.out.println("Total Employees: " + employeeCount);
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {

        Employee e1 = new Employee("Akash", 30000);
        Employee e2 = new Employee("Arun", 35000);
        Employee e3 = new Employee("Kumar", 40000);
        Employee e4 = new Employee("Rahul", 45000);
        Employee e5 = new Employee("Vijay", 50000);

        // Display employee details
        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        // Display total employee count
        Employee.displayCount();
    }
}
