import java.util.Arrays;
import java.util.HashSet;

public class ROTATE {

  public static void RotateByKpo(int[] arr,int k){
    int n=arr.length;
    k = k%n;

    int[] result = new int[n];
    for(int i=0; i<n; i++){
       result[(i + k) % n] = arr[i];
    }

    System.out.println(Arrays.toString(result));
  }

  //find the duplicates
  public static void duplicate(int[] arr){
    HashSet<Integer> seen = new HashSet<>();
    HashSet<Integer> duplicates=new HashSet<>();

    for (int num:arr) {
       if(!seen.add(num)){
          duplicates.add(num);
       }
    }

    System.out.println(duplicates);
  }
  

  public static void FindSecondLargest(int[] arr){
    int largest= Integer.MIN_VALUE;
    int SecondLargest=Integer.MIN_VALUE;
     
    for (int i : arr) {
      if(i > largest){
        SecondLargest =largest;
        largest= i;
      } else if (i > SecondLargest && i != largest ){
        SecondLargest = i;
      }
    }
    System.out.println(SecondLargest);
  }


  //reverse a array without using extra array
  public static void REVERSEARRAY(int[] arr){
    int left =0;
    int right =arr.length-1;

    while(left < right){
      int temp= arr[left];
      arr[left] = arr[right];
      arr[right] = temp;

      left++;
      right--;
    }

    for (int i : arr) {
      System.out.print(i+" ");
    }

  }
  public static void main(String[] args) {
    int[] arr ={1,2,3,4,4,5,5};
    RotateByKpo(arr,2);
    // REVERSEARRAY(arr);
    FindSecondLargest(arr);
    duplicate(arr);
  }
}
