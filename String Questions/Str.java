public class Str {

  public static String Reverse(String str){
    String revrse ="";
    for (int i = str.length()-1;  i>=0; i--) {
      revrse+= str.trim().charAt(i);
    }
    return  revrse;
  }

  public static String Revrse(String str){
     return new StringBuilder(str).reverse().toString().trim();
  }
  
  public static Boolean Palindrom(String str){
    int left =0;
    int right=str.length()-1;
    while(left < right){
      if(str.toLowerCase().charAt(right) != str.toLowerCase().charAt(left)){
         return false;
      }
      left++;
      right--;
    }
    return true;
  }

  public static void CountVowel(String str){
   int vowels=0;
   int consonants=0;
   str =  str.trim();
    for (int i = 0; i < str.length(); i++) {
      char ch= str.toLowerCase().charAt(i);
      if(ch == 'a' || ch == 'e' || ch == 'i' ||ch == 'o' || ch == 'u'){
          vowels++;
      }else{
        consonants++;
      }
    }
    System.out.println(str.length());
    System.out.println("Vowels = " +vowels);
    System.out.println("Consonants = " +consonants);
  }

  public static String ToConvertCase(String str) {
    StringBuilder result = new StringBuilder();

    for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);

        if (ch >= 'A' && ch <= 'Z') {
            result.append(Character.toLowerCase(ch));
        } else if (ch >= 'a' && ch <= 'z') {
            result.append(Character.toUpperCase(ch));
        } else {
            result.append(ch);
        }
    }

    return result.toString();
}
     
     public static void main(String[] args){
     String str = " Hello  Madam saa";
    //  System.out.println(str.length());
    //  System.out.println(Reverse(str));
    //  System.out.println(Palindrom(str));
    //  CountVowel(str);
     System.out.println(ToConvertCase(str));
  }
}
