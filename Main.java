import java.util.*;

public class Main {
    public static void main(String[] args) {
        String[] operations = {"5", "2", "C", "D", "+"};
        Stack<Integer> st = new Stack<>();

        for (String op : operations) {
            if (op.equals("C")) {
                st.pop();
            } else if (op.equals("D")) {
                st.push(2 * st.peek());
            } else if (op.equals("+")) {
                int a = st.pop();
                int b = st.peek();
                st.push(a);
                st.push(a + b);
            } else {
                st.push(Integer.parseInt(op));
            }
        }
        int ans = 0;
        while (!st.empty()) {
            ans += st.pop();
        }
        System.out.println(ans);
    }
}
