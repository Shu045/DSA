import java.util.Stack;
import java.util.HashMap;


public class Solution{
  public boolean isValid(String s){
    Stack<Character> s = new Stack<>();
    HashMap<Character, Character> m = new HashMap<>();

    m.put('[', ']');
    m.put('{', '}');
    m.put('(', ')');

    for (char c : s.toCharArray()){
      if(m.containsValue(c)){
        s.push(c);
      }
      char c = s.peek();
      if(m.get(c) != )
    }


  }
}
