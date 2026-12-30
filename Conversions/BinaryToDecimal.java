package Conversions;
import java.util.Scanner;
public class BinaryToDecimal {
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int dec = 0;
int i=0;
while(n>0){
    dec += (n%10)*(Math.pow(2,i++));
    n/=10;
}
System.out.println(dec);
sc.close();
}
}
