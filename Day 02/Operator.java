class Main{
    public int a;
    void printA(){
        System.out.println(a);
    } 
}
class Operator{
    public static void main(String[] args){
        Main obj = new Main();
        obj.a = 10;
        obj.printA();
    }
}