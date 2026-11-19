public class LeetCode {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int n = arr.length;
        int[] result = removeDuplicates(arr, n);
        System.out.println("Array after removing duplicates:");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }

    public static int[] removeDuplicates(int[] arr, int n) {
        if (n == 0 || n == 1) {
            return arr;
        }
        int[] temp = new int[n];
        int j = 0;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] != arr[i + 1]) {
                temp[j++] = arr[i];
            }
        }
        temp[j++] = arr[n - 1];
        int[] result = new int[j];
        for (int i = 0; i < j; i++) {
            result[i] = temp[i];
        }
        return result;
    }

    //Remove Duplicates from Sorted Array
    public int removeDuplicates(int[] nums) {
        int j = 1;
      for (int i = 1; i < nums.length; i++) {
          if(nums[i] != nums[i - 1]) {
              nums[j] = nums[i];
              j++;
          }
        }
        return j;
    }


    public static int[] twoSum(int[] num, int target) {
        for(int i =0; i<num.length; i++){
            for(int j=i+1; j<num.length; j++){
                if(num[i]+num[j] == target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{0,0};   
    }
}