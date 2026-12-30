package Conversions;

import java.util.HashMap;
import java.util.Scanner;

public class HexaToOctal {
        public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String hex = sc.nextLine();
        int len = hex.length()-1;
        double dec=0;
        HashMap<Character,Double> map = new HashMap<>();
        map.put('A',10.0);
        map.put('B',11.0);
        map.put('C',12.0);
        map.put('D',13.0);
        map.put('E',14.0);
        map.put('F',15.0);
        int i=0;
        while(len>=0){
            char n = hex.charAt(len);
            if(n-'0'>9){
                dec = map.get(n)*(Math.pow(16,i));
            }
            else{
                dec = (n-'0')*(Math.pow(16,i));
            }
            i++;
            len--;
        }
        System.out.println("Decimal Value: "+ (int)dec);
        int n = (int)dec;
        String oct = "";
    while(n>0){
        oct = (n%8)+oct; 
        n /=8;
    }
    System.out.println("Octal Value: "+oct);

    sc.close();
        }
}
