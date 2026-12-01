import java.util.Arrays;
import java.util.HashMap;

public class que {
 
  public static void Count(String str){
    HashMap<Character,Integer> hp= new HashMap<>();

    for(char ch:str.toCharArray()){
      hp.put(ch,hp.getOrDefault(ch,0) +1);
    }

    System.out.println(hp);
  }

  public static boolean CheckAnagram(String str1,String str2){
    char[] a1= str1.toLowerCase().toCharArray();
    char[] a2=str2.toLowerCase().toCharArray();

    Arrays.sort(a1);
    Arrays.sort(a2);
  
    if(Arrays.equals(a1,a2)){
      return true;
    }
    return false;
  
  }
  public static void main(String[] args) {
    String s1 = "listen";
    String s2 = "silent";
    System.out.println(CheckAnagram(s1, s2));
    Count("HELLO");
  }
}
