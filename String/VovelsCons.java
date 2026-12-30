package String;

public class VovelsCons {
    public static void main(String[] args){
        String name = "Java Programming";

        String nameLower = name.toLowerCase();
        int vowels=0;
        int cons = 0;
        
        for(int i=0;i<name.length();i++){
            char ch = nameLower.charAt(i);
            if('a'<=ch && ch<='z'){
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                vowels++;
            }
            else if(ch ==' '){
                continue;
            }
            else{
                cons++;
            }
            }
        }
        System.out.println("Number of Vowels: "+vowels);
        System.out.println("Number of Consonants: "+ cons);
    }
}
