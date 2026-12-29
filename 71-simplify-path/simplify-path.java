class Solution {
    public String simplifyPath(String path) {
        String[] arr = path.split("/");
        Stack<String> st = new Stack<>();
        for(String str : arr){
            if(str.equals(".") || str.equals("")) continue;
            else if(str.equals("..")) {
                if(!st.isEmpty()) st.pop();
            }else st.push(str);
        }
        Stack<String> s = new Stack<>();
        while(!st.isEmpty()) s.push(st.pop());
        StringBuilder sb = new StringBuilder();
        while(!s.isEmpty()) {
            sb.append("/");
            sb.append(s.pop());
        }
        return (sb.isEmpty()) ? "/" : sb.toString();
    }
}