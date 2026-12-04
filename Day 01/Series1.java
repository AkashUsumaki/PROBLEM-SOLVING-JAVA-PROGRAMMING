public class Series1 {
    int x;
    int n;
    public Series1(){
        x = 3;
        n=5;
    }
    public void printSeries(){
        for(int i=1;i<=n;i++){
            System.out.print(x*i + " ");
        }
    }
    public static void main(String[] args){
        Series1 s1 = new Series1();
        s1.printSeries();
    }
}
