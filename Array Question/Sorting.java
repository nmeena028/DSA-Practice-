public class Sorting {


  //Large element comes to the end of array
  public static void Bubblesort(int[] arr){
      for(int term=0; term<arr.length-1; term++){
         for(int j=0; j<arr.length-1-term; j++){
            if(arr[j] > arr[j+1]){
              ///SWAP 
              int temp= arr[j];
              arr[j]=arr[j+1];
              arr[j+1]=temp; 
            }
         }
      }
    }
   
  //Pick the smallest element (from unsorted array), put it at the beginning 
  public static void SelectionSort(int[] arr){
    for(int i=0; i<arr.length-1; i++){
      int min=i;
      for(int j=i+1; j<arr.length; j++){
        if(arr[j] < arr[min]){
          min = j;
        }
      }
      ///Swap
      int temp = arr[min];
         arr[min] = arr[i];
         arr[i]=temp;
    }
  }

  //pick an element(from unsorted part) and place in the right pos in sortes array
  public static void InsertionSort(int[] arr){
     for(int i=1; i<arr.length; i++){
        int curr = arr[i];
        int prev = i-1;
        //finding out the correct position to insert
        while(prev >= 0 && arr[prev] > curr){
           arr[prev+1] = arr[prev];
           prev--;
        }
        //insert
        arr[prev+1] = curr;
     }

  }

  //print array
  public static void printarr(int[] arr){
    for(int i=0; i<arr.length; i++){
      System.out.print(arr[i]+" ");
    }
  }
   
  public static void main(String[] args) {
    int[] arr= {2,5,4,3,1};
    InsertionSort(arr);
    printarr(arr);
  }
}