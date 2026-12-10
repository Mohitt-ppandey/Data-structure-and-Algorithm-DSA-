import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

class Solution {
    public String reverseWords(String s) {
        StringTokenizer st = new StringTokenizer(s);
        Deque<String> stack = new ArrayDeque<>();
        while (st.hasMoreTokens()) {
            stack.push(st.nextToken());
        }
        return String.join(" ", stack);
    }
}