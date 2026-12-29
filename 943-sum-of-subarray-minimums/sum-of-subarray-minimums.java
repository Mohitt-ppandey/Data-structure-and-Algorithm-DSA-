class Solution {
    static int mod = (int) 1e9+7;
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int[] pse = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]) st.pop();
            pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
            // if(st.isEmpty()){
            //     pse[i] = -1;
            //     st.push(i);
            // }else {
            //     pse[i] = st.peek();
            //     st.push(i);
            // }    
        }
        Stack<Integer> stk = new Stack<>();
        int[] nse = new int[n];
        for(int i=n-1; i>=0; i--){
            while(!stk.isEmpty() && arr[stk.peek()] > arr[i]) stk.pop();
            nse[i] = stk.isEmpty() ? n : stk.peek();
            stk.push(i);
            // if(stk.isEmpty()){
            //     nse[i] = n;
            //     stk.push(i);
            // }else {
            //     nse[i] = stk.peek();
            //     stk.push(i);
            // }    
        }
        long ans = 0;
        for(int i=0; i<n; i++){
            long x = ((long)(i-pse[i]) * (nse[i]-i))%mod;
            long num = (arr[i]*x)%mod;
            ans = ((ans + num)%mod)%mod;
        }
        return (int)ans;
    }
}