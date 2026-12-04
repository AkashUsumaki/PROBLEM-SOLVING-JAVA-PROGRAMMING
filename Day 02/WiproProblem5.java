import java.util.Scanner;
public class WiproProblem5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the limit:");
        int n = sc.nextInt();
        int a,b,c=0;
        for(int i=0;i<=n;i++){
            a=i;
            double srt;                                 // A^2 + B^2 = C^2
            for(int j=i+1;j<=n;j++){
                for(int k=j+1;k<=n;k++){
                c=k;
                b=j;
                srt = (a*a) + (b*b);
                if((c*c) == srt){
                    System.out.println(a+" "+b+" "+c+" ");
                }}
            }
            
        }
sc.close();
    }
}
