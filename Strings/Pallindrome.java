public class Pallindrome{

  static boolean isPallindrome(String str){
    int left = 0;
    int right = str.length() - 1;

    while (left < right){
      if (str.charAt(left) != str.charAt(right)){
        return false;
      }

      left++;
      right--;
    }

    return true;
  }

  public static void main(String[] args){
    String str = "madama";

    if (isPallindrome(str)){
      System.out.print("YES");
    }else{
      System.out.print("NO");
    }

  }

}
