class Solution {
    public int calculate(String s) {
        char[] arr = s.toCharArray();
        Stack<Integer> st = new Stack<>();
        int num = 0;
        int ans = 0;
        int sign = 1;
        for(int i=0; i<arr.length; i++) {
            int x = arr[i] - '0';
            if(x >= 0 && x <= 9){
                num = num*10 + x;
            }else if(arr[i] == '+'){
                ans += (num*sign);
                num = 0;
                sign = 1;
            }else if(arr[i] == '-'){
                ans += (num*sign);
                num = 0;
                sign = -1;
            }else if(arr[i] == '('){
                st.push(ans);
                st.push(sign);
                ans = 0;
                num = 0;
                sign = 1;
            }else if(arr[i] == ')'){
                ans += (num*sign);
                num = 0;
                int sgn = st.pop();
                int last = st.pop();
                ans *= sgn;
                ans += last;
            }
        }
        ans += (num*sign);
        return ans;
    }
}