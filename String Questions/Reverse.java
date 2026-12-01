public class Reverse {

  public static String reverseStrByWord(String str){
    if (str == null || str.trim().isEmpty()) {
      return "";
    }

    String[] reverseStr = str.trim().split("\\s+");
    for (int left = 0, right = reverseStr.length - 1; left < right; left++, right--) {
      String temp = reverseStr[left];
      reverseStr[left] = reverseStr[right];
      reverseStr[right] = temp;
    }

    return String.join(" ", reverseStr);
  }
  public static void main(String[] args){

    String str = "Hello, World From , nitin , Meena";
    System.out.println(reverseStrByWord(str));

  }
}
