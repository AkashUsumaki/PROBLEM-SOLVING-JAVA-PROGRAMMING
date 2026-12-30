package Conversions;
import java.util.Scanner;
public class OctalToBinary {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] sub = {"000","001","010","011","100","101","110","111"};
        String bin = "";
        while(n>0){
            bin  = sub[(n%10)] + bin;
            n /=10;
        }
System.out.println("Binary Value: "+bin);
sc.close();
    }
}
