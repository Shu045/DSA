import java.util.*;

public class MaxSum{

  static int maxSumBrutForce(int[] arr, int k){
    int maxSum = Integer.MIN_VALUE;

    for (int i = 0; i <= arr.length - k; i++){
      int sum = 0;

      for (int j = i; j < i + k; j++){
        sum += arr[j];
      }

      maxSum = Math.max(maxSum, sum);

    }

    return maxSum;

  }

  static int maxSumSubarray(int arr[], int k){
    int n = arr.length;

    if (k <= 0 || k > n){
      throw new IllegalArgumentException("Invalid k");
    }

    int windowSum = 0;

    for (int i = 0; i < k; i++){
      windowSum += arr[i];
    }

    int maxSum = windowSum;

    for (int i = k; i < n; i++){
      windowSum += arr[i];
      windowSum -= arr[i - k];

      maxSum = Math.max(windowSum, maxSum);

    }

    return maxSum;
  }

  public static void main(String[] args){

    int[] arr = {2, 1, 5, 1, 3, 2};
    int k = 3;

    System.out.println("Brutforce : " +maxSumBrutForce(arr, k));
  }
}
