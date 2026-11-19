public class Reversestring {


  public static int reverseString(String str) {
    StringBuilder reversed = new StringBuilder(str);
    reversed.reverse().toString();
    System.out.println(reversed);
    for(int i=0; i<reversed.length(); i++){
      if(reversed.charAt(i) == str.charAt(i)){
        return i;
      }
    }
    return 0;
  } 

  public static void reverseString1(String str) {
    String s = "";
    for(int i=str.length()-1; i>=0; i--){
      s += str.charAt(i); 
    }
    System.out.println(s);    
  }

  public static void reverseString2(String str) {
    char[] arr = str.toCharArray();
    int left = 0;
    int right = arr.length - 1;
    while(left < right){
      char temp = arr[left];
      arr[left] = arr[right];
      arr[right] = temp;
      left++;
      right--;
    }
    String reversed = new String(arr);
    System.out.println(reversed);
  }

  public static void main(String[] args){

    String str = "Hello World";
    // int index = reverseString(str);
    System.out.println("Original String: " + str);
    // System.out.println("Index of first matching character: " + index);
    reverseString1(str);
  }
  
}
