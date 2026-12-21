// Abstract Base Class
abstract class Employee {
    protected String employeeId;
    protected String name;
    protected int daysPresent;
    protected int daysAbsent;

    // Attendance policy code must remain unchanged once assigned
    final String attendancePolicyCode;

    Employee(String employeeId, String name, String attendancePolicyCode) {
        this.employeeId = employeeId;
        this.name = name;
        this.attendancePolicyCode = attendancePolicyCode;
    }

    // Common method to record attendance
    public void recordAttendance(int daysPresent, int daysAbsent) {
        this.daysPresent = daysPresent;
        this.daysAbsent = daysAbsent;
    }

    // Abstract method: Salary deduction differs by employee category
    public abstract double calculateSalaryDeduction();

    // Common attendance reporting mechanism - final so subclasses cannot alter it
    public final void generateAttendanceReport() {
        System.out.println("----------------------------------------");
        System.out.println("Employee ID      : " + employeeId);
        System.out.println("Employee Name    : " + name);
        System.out.println("Category         : " + this.getClass().getSimpleName());
        System.out.println("Policy Code      : " + attendancePolicyCode);
        System.out.println("Days Present     : " + daysPresent);
        System.out.println("Days Absent      : " + daysAbsent);
        System.out.println("Salary Deduction : ₹" + calculateSalaryDeduction());
    }
}

// Subclass 1: Permanent Employee
class PermanentEmployee extends Employee {
    private double dailySalary;
    private static final int PAID_LEAVE_ALLOWANCE = 2; // 2 free leaves per month

    PermanentEmployee(String employeeId, String name, String policyCode, double dailySalary) {
        super(employeeId, name, policyCode);
        this.dailySalary = dailySalary;
    }

    // Permanent rule: Deduction applies only to absences exceeding paid leave allowance
    @Override
    public double calculateSalaryDeduction() {
        int chargeableDays = Math.max(0, daysAbsent - PAID_LEAVE_ALLOWANCE);
        return chargeableDays * dailySalary;
    }
}

// Subclass 2: Contract Employee
class ContractEmployee extends Employee {
    private double dailyRate;

    ContractEmployee(String employeeId, String name, String policyCode, double dailyRate) {
        super(employeeId, name, policyCode);
        this.dailyRate = dailyRate;
    }

    // Contract rule: Every absent day is deducted at full daily rate (no paid leave)
    @Override
    public double calculateSalaryDeduction() {
        return daysAbsent * dailyRate;
    }
}

// Driver Class
public class EmployeeAttendance{
    public static void main(String[] args) {
        Employee perm = new PermanentEmployee("EMP-101", "Arjun Kumar", "POL-PERM-2026", 2000.0);
        Employee contract = new ContractEmployee("CON-202", "Priya Sharma", "POL-CONT-2026", 1500.0);

        perm.recordAttendance(26, 4);      // 2 paid leaves -> 2 days deducted
        contract.recordAttendance(27, 3);  // No paid leave -> 3 days deducted

        System.out.println("=== Employee Attendance Reports ===");
        perm.generateAttendanceReport();
        contract.generateAttendanceReport();
    }
}