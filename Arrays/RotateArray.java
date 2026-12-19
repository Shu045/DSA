import java.util.Arrays;

public class RotateArray{
  public static void main(String[] args){
    int[] arr = {1, 2, 3, 4, 5};

    int left = 0;
    int right = arr.length - 1;

    while (left < right){
      int tmp = arr[left];
      arr[left] = arr[right];
      arr[right] = tmp;

      left++;
      right--;
    }

    System.out.println(Arrays.toString(arr));
  }

  
}
