public class Series2 {
    int x;
    int n;
    public Series2(int x, int n){
        this.x = x;
        this.n = n;
    }
    public void printSeries(){
        for(int i=1;i<=n;i++){
            System.out.print(1.0/(x*i) + " ");
        }
    }
    public static void main(String[] args){
        Series2 s2 = new Series2(3, 5);
        s2.printSeries();
    }
}
