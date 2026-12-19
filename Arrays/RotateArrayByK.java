import java.util.Arrays;

public class RotateArrayByK{

  static void reverse(int[] arr, int left, int right){
    while (left < right){
      int tmp = arr[left];
      arr[left] = arr[right];
      arr[right] = tmp;

      left++;
      right--;
    }

  }

  static void rotateByK(int[] arr, int k){
    int n = arr.length;

    if (n == 0) return;

    k = k % n; 

    reverse(arr, 0, n - 1);
    reverse(arr, 0, k - 1);
    reverse(arr, k, n - 1);


  }

  public static void main(String[] args){
    int[] arr = {1, 2, 3, 4, 5, 6, 7};

    rotateByK(arr, 3);


    System.out.println(Arrays.toString(arr));
  }
  
}
