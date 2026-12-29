class Solution {
    public int evalRPN(String[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for(String s : arr){
            if(s.equals("+")){
                int a = st.pop();
                int b = st.pop();
                st.push(a+b);
            }else if(s.equals("-")){
                int a = st.pop();
                int b = st.pop();
                st.push(b-a);
            }else if(s.equals("*")){
                int a = st.pop();
                int b = st.pop();
                st.push(a*b);
            }else if(s.equals("/")){
                int a = st.pop();
                int b = st.pop();
                st.push(b/a);
            }else {
                int x = Integer.parseInt(s);
                st.push(x);
            }
        }
        return st.pop();
    }
}