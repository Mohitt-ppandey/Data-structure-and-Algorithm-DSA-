class Solution {
    public long subArrayRanges(int[] arr) {
        int n = arr.length;
        int[] pse = new int[n];
        int[] nse = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]) st.pop();
            pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);    
        }
        Stack<Integer> stk = new Stack<>();
        for(int i=n-1; i>=0; i--){
            while(!stk.isEmpty() && arr[stk.peek()] > arr[i]) stk.pop();
            nse[i] = stk.isEmpty() ? n : stk.peek();
            stk.push(i);   
        }

        int[] pge = new int[n];
        int[] nge = new int[n];
        Stack<Integer> st1 = new Stack<>();
        for(int i=0; i<n; i++){
            while(!st1.isEmpty() && arr[st1.peek()] <= arr[i]) st1.pop();
            pge[i] = st1.isEmpty() ? -1 : st1.peek();
            st1.push(i);  
        }
        Stack<Integer> stk1 = new Stack<>();
        for(int i=n-1; i>=0; i--){
            while(!stk1.isEmpty() && arr[stk1.peek()] < arr[i]) stk1.pop();
            nge[i] = stk1.isEmpty() ? n : stk1.peek();
            stk1.push(i);   
        }
        long min = 0;
        for(int i=0; i<n; i++){
            min += (long) arr[i] * (i - pse[i]) * (nse[i] - i);
        }
        long max = 0;
        for(int i=0; i<n; i++){
            max += (long) arr[i] * (i - pge[i]) * (nge[i] - i);
        }
        return max - min;
    }
}