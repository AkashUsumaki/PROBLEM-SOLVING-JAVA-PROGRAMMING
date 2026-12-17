class Akash {
static int i;

void display(){
    i+=1;
    System.out.println(i);
}
static void call(Akash m){
    m.display();
}
}
class StaticMember{
public static void main(String[] args){
    Akash o1 = new Akash();
    Akash o2 = new Akash();
    o1.display();
    o2.display();
    Akash.call(o2);
}
    

}
