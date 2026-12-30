package String;
import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        char[] charName = name.toCharArray();
        char[] revName = new char[charName.length];
        int j=0;
        int len = charName.length;
        for(int i=charName.length-1;i>=0;i--){
            if(j<len){
            revName[j] = charName[i];
            j++;}
        }
        String revInString = new String(revName);
        if(revInString.equals(name)){
            System.out.println("It is Palindrome!");
        }
        else{
            System.out.println("It is not Palindrome!");
        }
    }
}
