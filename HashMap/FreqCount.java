import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;


public class CharFreqCount{
  public static void main(String[] args){
    HashMap<Integer, Integer> map = new HashMap<>();

    int[] arr = {1, 2, 3, 4, 2, 3, 1, 4, 5};

    for (int i = 0; i < arr.length; i++){
      map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
    }


  System.out.println(Arrays.toString(arr));
   for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            System.out.println(
                entry.getKey().toString() + " = " + entry.getValue().toString()
            );
    }

  }
}
