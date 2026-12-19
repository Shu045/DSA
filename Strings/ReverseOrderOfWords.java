public class ReverseOrderOfWords{

  public static void main(String[] args){
    String str = "JAVA IS VERY EASY";

    String[] words = str.trim().split("\\s+");

    StringBuilder result = new StringBuilder();

    for (int i = words.length - 1; i >= 0; i--){
      result.append(words[i]);

      if (i != 0) {
        result.append(" ");
      }
    }

    System.out.print(result.toString());

  }
}

