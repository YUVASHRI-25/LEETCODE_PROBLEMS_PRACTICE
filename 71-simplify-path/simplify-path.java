
import java.util.*;

class Solution {
    public String simplifyPath(String path) {
        Stack<String> st = new Stack<>();

        String[] arr = path.split("/");

        for (int i = 0; i < arr.length; i++) {
            String s = arr[i];

            if (s.equals("") || s.equals(".")) {
                continue;
            }
            else if (s.equals("..")) {
                if (!st.isEmpty()) {
                    st.pop();
                }
            }
            else {
                st.push(s);
            }
        }

        return "/" + String.join("/", st);
    }
}
