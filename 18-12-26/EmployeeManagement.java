class Employee{
    int ID;
    String name;
    Employee(int ID,String name){
this.ID = ID;
this.name = name;
    }
    protected double CalculateSalary(){
       return 0.0;
    }
}

class PermanentEmployee extends Employee{
    double salary;
    PermanentEmployee(int ID,String name,double salary){
        super(ID,name);
        this.salary = salary;
       
    }
     protected double CalculateSalary(){
        System.out.println("======================================");
        System.out.println("Employee ID: "+ID);
        System.out.println("Permanent Employee: "+ name);
        System.out.println("Salary: ");
         return salary+(salary*0.30);
    }
}
class ContractEmployee extends Employee{
    int workingDays;
    double oneDaySalary;
    ContractEmployee(int ID,String name,int workingDays, double oneDaySalary){
        super(ID,name);
        this.workingDays=workingDays;
        this.oneDaySalary=oneDaySalary;

    }
    protected double CalculateSalary(){
        System.out.println("======================================");
        System.out.println("Employee ID: "+ID);
        System.out.println("Contract Employee: "+ name);
        System.out.println("Salary: ");
        return workingDays*oneDaySalary;
    }
}
class InternEmployee extends Employee{
    double stdSalary;
    InternEmployee(int ID,String name,double stdSalary){
        this.stdSalary = stdSalary;
        super(ID,name);
    }
    protected double CalculateSalary(){
        System.out.println("======================================");
        System.out.println("Employee ID: "+ID);
        System.out.println("Intern Employee: "+ name);
        System.out.println("Salary: ");
        return stdSalary;
    }
}

public class EmployeeManagement {
    public static void main(String[] args){
        Employee pe = new PermanentEmployee(1,"Akash",60000);
        Employee ce = new ContractEmployee(2,"Suresh",25,2000);
        Employee ie = new InternEmployee(3,"Vijay",20000);
        System.out.println(pe.CalculateSalary());
        System.out.println(ce.CalculateSalary());
        System.out.println(ie.CalculateSalary());
        

    }
}
