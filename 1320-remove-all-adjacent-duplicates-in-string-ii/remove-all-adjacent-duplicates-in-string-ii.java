class Solution {
    class pair{
        char ch;
        int count;
        pair(char ch , int count){
            this.ch = ch;
            this.count = count;
        }
    }
    public String removeDuplicates(String s, int k) {
        int n = s.length();
        Stack<pair> st = new Stack<>();
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if(st.isEmpty() || st.peek().ch != ch) st.push(new pair(ch , 1));
            else{
                pair top = st.pop();
                st.push(new pair(top.ch , top.count+1));
            }
            pair top = st.peek();
            if(top.count == k) st.pop();
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()) {
            pair top = st.pop();
            for(int i=0; i<top.count; i++) sb.append(top.ch);
        }
        return sb.reverse().toString();
    }
}