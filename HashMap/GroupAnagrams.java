import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Arrays;

public class GroupAnagrams{

  static List<List<String>> groupAnagrams(String[] strs){
    HashMap<String, List<String>> map = new HashMap<>();

    for (String word : strs){
      
      char[] c = word.toCharArray();
      Arrays.sort(c);

      String key = new String(c);

      map.putIfAbsent(key, new ArrayList<>());
      map.get(key).add(word);

    }

    
    System.out.println(map);

    return new ArrayList<>(map.values());
  }

  public static void main(String[] args){
     String[] strs = {
            "eat", "tea", "tan",
            "ate", "nat", "bat"
        };

    
    System.out.println(groupAnagrams(strs));

  }
}
