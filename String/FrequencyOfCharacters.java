package String;
import java.util.*;
public class FrequencyOfCharacters {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        char[] charName = name.toCharArray();
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i =0 ;i<name.length();i++){
            char ch= charName[i];
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        System.out.println(map);
    }
}
