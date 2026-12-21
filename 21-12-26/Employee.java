abstract class Employees{
    String name;
    int emp_id;
    Employees(String name,int emp_id){
        this.name = name;
        this.emp_id = emp_id;
    }
    abstract double salary();
    void display(){
        System.out.println("========================");
        System.out.println("Employee ID: "+ emp_id);
        System.out.println("Employee Name: "+ name);
        System.out.println("Employee Salary: "+ salary());
    }
}

class TeachingStaff extends Employees{
    double salary;
    double allowance;
    TeachingStaff(String name,int emp_id,double salary, double allowance){
        super(name,emp_id);
        this.salary  = salary;
        this.allowance = allowance;
    }
    double salary(){
        return salary+allowance;
    }
}

class AdministrativeStaff extends Employees{
    double salary;
    double allowance;
    AdministrativeStaff(String name,int emp_id,double salary, double allowance){
        super(name,emp_id);
        this.salary  = salary;
        this.allowance = allowance;
    }
    double salary(){
        return salary+allowance;
    }
}


class Employee{
    public static void main(String[] args){
        TeachingStaff ts = new TeachingStaff("Akash",100,80000,5000);
        ts.display();
        AdministrativeStaff as = new AdministrativeStaff("MadanGowri",102, 90000,10000);
        as.display();
    }
}