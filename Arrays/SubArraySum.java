import java.util.*;

public class SubArraySum{
  static int brutForce(int[] arr, int k){

    int count = 0;

    for (int i = 0; i < arr.length; i++){
      int sum = 0;

      for (int j = i; j < arr.length; j++){
        sum += arr[j];

        if (sum == k){
          count++;
        }
      }

    }

    return count;

  }

  static int byPrefixSum(int[] arr, int k ){
    //
  }

  public static void main(String[] args){

    int[] arr = {1, 2, 3};
    int k = 3;

    System.out.println("Brutforce : " + brutForce(arr, k));
  }
}
