import java.util.Arrays;

public class MoveZeroToEnd{

  static void move(int[] arr){

    int j = 0;

    for (int i = 0; i < arr.length; i++){
      if (arr[i] != 0){
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;

        j++;
      }
    }
  }

  public static void main(String[] args){
    int[] arr = {0, 1, 0, 2, 3, 4, 5, 0};

    move(arr);

    System.out.println(Arrays.toString(arr));
  }

}
