import java.util.*;
class pangram{
    public static void main(String a[]){
        String sentence = "thequickbrownfoxjumpsoverthelazydog";
        System.out.println(IsPangram(sentence));
    }  

    public static boolean IsPangram(String sentence){
         for(char ch = 'a'; ch<='z';ch++){
            if(sentence.indexOf(ch)==-1){
                return false;
            }
        }
        return true;
    }
    
}