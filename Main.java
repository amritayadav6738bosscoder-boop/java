import java.util.*;

public class Main {
    public static void main(String[] args) {
        String s = "hello";
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            st.push(ch);
        }

        String ans = "";
        while (!st.empty()) {
            ans += st.pop();
        }

        System.out.println(ans);
    }
}