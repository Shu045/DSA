public class RemoveDuplicatesFromSortedArray{

  static int solve(int[] arr){
    if (arr.length == 0){
      return 0;
    }

    int i = 0;
    
    for (int j = 1; j < arr.length - 1; j++){
      if (arr[i] != arr[j]){
        i++;
        arr[i] = arr[j];
      }
    }

    return i + 1;
  }

  public static void main(String[] args){
    int[] arr = {1, 1, 2, 3, 3, 4};

    System.out.println(solve(arr));

  }
}
