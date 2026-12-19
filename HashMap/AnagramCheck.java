import java.util.Arrays;

public class AnagramCheck{

  static boolean anagramCheckBySorting(String s1, String s2){
    if (s1.length() != s2.length()){
      return false;
    }

    char[] c1 = s1.toCharArray();
    char[] c2 = s2.toCharArray();

    Arrays.sort(c1);
    Arrays.sort(c2);

    return Arrays.equals(c1, c2);

  }
  public static void main(String[] args){

    String s1 = "nitin";
    String s2 = "nitia";

    System.out.println(anagramCheckBySorting(s1, s2));

  }
}
