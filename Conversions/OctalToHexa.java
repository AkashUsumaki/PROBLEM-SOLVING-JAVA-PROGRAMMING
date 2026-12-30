package Conversions;
import java.util.Scanner;
public class OctalToHexa {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int dec = 0;
        int i=0;
        while(n>0){
            dec += (n%10)*(Math.pow(8,i));
            n/=10;
            i++;
        }
        System.out.println("Decimal Value: "+ dec);
        String bin = "";
        while(dec>0){
            bin = (dec%2)+ bin;
            dec/=2;
        }
        System.out.println("Binary Value: "+ bin);
        sc.close();
    }   
}
