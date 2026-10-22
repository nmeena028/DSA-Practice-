import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class StringQuestions {

    public static void tokenizeString(String s){
         s = s.trim();

        if (s.isEmpty() || !s.matches(".*[A-Za-z].*")) {
            System.out.println(0);
            return;
        }
        String[] tokens = s.split("[^A-Za-z]+");

// 2. Total tokens print kar
        System.out.println(tokens.length);

// 3. Har token ko alag line mein print kar
        for (String token : tokens) {
            System.out.println(token);
        }
    }

    public static void SandLSubstring(String s , int k){
        String smallest = s.substring(0,k);
        String largest = s.substring(0,k);
        for (int i = 0; i <= s.length()-k; i++) {
                String t =  s.substring(i,i+k);
                if ( 0 < smallest.compareToIgnoreCase(t)){
                    smallest =t;
                }
                if (0 > largest.compareToIgnoreCase(t)) {
                    largest =t;
            }
        }
        System.out.println( "largest substring == "+ largest);
        System.out.println( "Smallest substring =="+ smallest);

    }

    public static boolean validAnagram(String s1,String s2){
        if(s1.length() != s2.length()){
            return false;
        }
        char[] A1=s1.toLowerCase().toCharArray();
        char[] A2=s2.toLowerCase().toCharArray();
        Arrays.sort(A1);
        Arrays.sort(A2);
        if(Arrays.equals(A1,A2)){
            return true;
        }
        return false;
    }
    public static boolean validAnagram2nd(String s1,String s2){
        if(s1.length() != s2.length()){
            return false;
        }
        HashMap<Character,Integer> counter = new HashMap<>();
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.toLowerCase().charAt(i);
            counter.put(ch,counter.getOrDefault(ch,0)+1);
        }
        for (int i = 0; i < s2.length(); i++) {
            char ch = s2.toLowerCase().charAt(i);
            int n = counter.get(ch);
            if (n <=0) {
                return false;
            }
            counter.put(ch, counter.get(ch) - 1);
        }
        return true;
    }

    /// find the factorial of given number
    public static int Find_Factorial(int num) {
        if (num == 1) {
            return 1;
        } else if (num == 0) {
            return 0;
        }
        return Find_Factorial(num - 1) * num;
    }

    // find the check whether a given character is alphabet or not
    public static String check_character(char ch) {
        if (ch >= 'A' && ch <= 'Z' || ch >= 'a' && ch <= 'z') {
            return "Character is Alphabet";
        } else {
            return "Character is not a Alphabet";
        }
    }

    public static int sum_of_digits(int num){
       int sum =0;
        while (num != 0) {
            int remender = num % 10;
            sum += remender;
            num = num/10;
        }
        return sum;
    }

    public static void main(String[] args) {

        String s ="       YES    leading spaces   are valid,    problemsetters are evillllll";

        tokenizeString(s);
        System.out.println("\n\n");
    }
}