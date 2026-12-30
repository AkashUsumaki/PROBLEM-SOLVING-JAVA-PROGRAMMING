package Conversions;

import java.util.Scanner;

public class BinaryToHexa {
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);
String n = sc.nextLine();
int len = n.length()-1;
String hex ="";
int i=0;
while(len>=0){
    int n1 = n.charAt(len);
    String n1s ="";
    if(n1>9){
    switch(n1){
        case 65:
            hex ="A"+hex;
            break;
        case 66:
            hex ="B"+hex; 
            break;
        case 67:
            hex ="C"+hex;
            break; 
        case 68:
            hex ="D"+hex;
            break; 
        case 69:
            hex ="E"+hex;
            break; 
        case 70:
            hex ="F"+hex; 
            break; 
    }}
    else{
        hex = n1+hex;
    }
    System.out.println(hex);
    //  hex += (n%10)*(Math.pow(2,i++));
    // n/=10;

// 12
sc.close();
len--;
}
}}
