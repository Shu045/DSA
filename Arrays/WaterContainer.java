import java.util.*;

public class WaterContainer{

  static int waterContainer(int[] arr){

    int left = 0;
    int right = arr.length - 1;

    int maxArea = 0;

    while (left < right){
      int width = right - left;

      int minHeight = Math.min(arr[left], arr[right]);

      int area = width * minHeight;

      if (area > maxArea){
        maxArea = area;
      }
      if (arr[left] < arr[right]){
        left++;
      }else{
        right--;
      }
    }

    return maxArea;
  }
  public static void main(String[] args){
    int[] heights = {1, 8, 6, 2, 5, 4, 8, 3, 7};


    System.out.println(waterContainer(heights));
  }
}
