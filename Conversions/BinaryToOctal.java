package Conversions;

import java.util.Scanner;

public class BinaryToOctal {
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int oct = 0;
int i=0;
while(n>0){
    oct += (n%10)*(Math.pow(8,i++));
    n/=10;
}
System.out.println(oct);
sc.close();
}
}
