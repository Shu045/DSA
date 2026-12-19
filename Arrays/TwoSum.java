import java.util.*;

public class TwoSum{

  static int[] twoSum(int[] arr, int target){
    HashMap<Integer, Integer> map = new HashMap<>();

    int left = 0;
    int right = arr.length - 1;

    while (left < right){
      int sum = arr[left] + arr[right];

      if (sum == target){
        return new int[]{left + 1, right + 1};
      }

      else if (sum < target){
        left++;
      }else{
        right--;
      }

    }

    return new int[]{-1, -1};


  }
  public static void main(String[] args){

    int[] arr = {2, 7, 11, 15};
    int target = 9;

    System.out.println(Arrays.toString(twoSum(arr, target)));


  }

}
