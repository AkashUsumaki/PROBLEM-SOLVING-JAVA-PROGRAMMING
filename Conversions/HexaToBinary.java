package Conversions;
import java.util.Scanner;
public class HexaToBinary {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String hex = sc.nextLine();
        int len = hex.length()-1;
         String[] sub = {"0000","0001","0010","0011","0100","0101","0110","0111","1000","1001"};
         String bin = "";
        while(len>=0){
            char n = hex.charAt(len);
            if(n >= '0' && n <= '9'){
            bin  = sub[(n-'0')] + bin;
            }
            else{
                switch(n){
                    case 'A':
                        bin  = "1010" + bin;
                        break;
                        
                    case 'B':
                        bin  = "1011" + bin;
                        break;
                        
                    case 'C':
                        bin  = "1100" + bin;
                        break;
                        
                    case 'D':
                        bin  = "1101" + bin;
                        break;
                        
                    case 'E':
                        bin  = "1110" + bin;
                        break;
                        
                    case 'F':
                        bin  = "1111" + bin;
                        break;
                }
            }
            len--;
        }
System.out.println("Binary Value: "+bin);
sc.close();
    }
}
