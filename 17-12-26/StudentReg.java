class Register{
    int id;
    String name;
    static int count;
    Register(int id,String name){
        this.id=id;
        this.name = name;
        count++;
    }
    void display(){
        System.out.println("Student "+ count);
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
    }
}



public class StudentReg {
    public static void main(String[] args){
        Register r1 = new Register(1,"Akash");
        r1.display();
        Register r2 = new Register(2,"Madhankant");
        r2.display();
        Register r3 = new Register(3,"Bharath");
        r3.display();
        Register r4 = new Register(4,"Magesh");
        r4.display(); 
        System.out.println("Total Register: "+Register.count);
    }
}
