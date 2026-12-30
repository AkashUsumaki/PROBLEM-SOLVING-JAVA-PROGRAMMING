package Conversions;

import java.util.Scanner;

public class DecimalToHexa {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    String hex = "";
    String smod = "";
    while(n>0){
        int mod = n%16;
        smod = ""+mod;
        if(mod>9){
            switch(mod){
                case 10:
                    smod = "A";
                case 11:
                    smod = "B";
                case 12:
                    smod = "C";
                case 13:
                    smod = "D";
                case 14:
                    smod = "E";
                case 15:
                    smod = "F";
            }
        }
        hex = smod+hex; 
        n /=16;
    }
    System.out.println(hex);
    sc.close();
}
}
