import java.util.Arrays;
import java.util.HashMap;

public class ArrayQ {

    public static void print(){
        int n =5;
        for (int i = 1; i<=n; i++) {
            for (int s=1; s<=n-i; s++) {
                System.out.print(" ");
            }
            for (int j=1; j<=i-1; j++) {
                System.out.print(j);
            }
            for (int j=i; j>=1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static int BinarySearch(int[] array, int key){
        int start =0, end =array.length;
        while(start <= end){
            int mid = (start + end)/2;
            if (array[mid]==key){
                return mid;
            }
            if(array[mid] > key){
                end = mid;
            } else if(array[mid] < key) {
                start =mid;
            }
        }
        return -1;
    }

    public static void findlargest(int[] arr){
        int l =Integer.MIN_VALUE;
        int m =Integer.MAX_VALUE;
        for(int i =0; i<arr.length; i++){
            if(arr[i]>l){
                l=arr[i];
            }else if(arr[i]<m) {
               m=arr[i];
            }
        }
        System.out.println("Largest number of Array "+l);
        System.out.println("Smallest number of Array "+m);
    }

    public static int[] reverse(int[] arr){
        int start=0, end=arr.length-1;
        while (start<end){
            int k =arr[start];
            arr[start] = arr[end];
            arr[end]=k;
            start++;
            end--;
        }
        return arr;
    }

    public static void uniquePair(int[] arr){
        for(int i =0; i<arr.length; i++){
            int curr = arr[i];
            for (int j =i+1; j<arr.length; j++){
                System.out.print("("+curr+","+arr[j]+")  ");
            }
            System.out.println();
        }
    }
    public static void subarray(int[] a){
        int ts=0;
        for (int i = 0; i < a.length; i++) {
            for(int j = i; j <a.length; j++) {
                for (int k = i; k <=j ;   k++) {
                    System.out.print(a[k]+" ");
                }
                System.out.println();
                ts++;
            }
            System.out.println();
        }
        System.out.println(" =   = "+ts);
    }

    public static int Maximum_number(int[] arr) {
        int max = 0;
        int min = 1;
        for (int i = 0; i < arr.length; i++) {
            min = arr[i];
            if (max < min) {
                max = min;
            }
        }
        return max;
    }

    public static void main(String [] args){
//        System.out.println(validAnagram("anagram","margana"));
//        System.out.println(validAnagram2nd("anagram","margana"));
    
    }

}
