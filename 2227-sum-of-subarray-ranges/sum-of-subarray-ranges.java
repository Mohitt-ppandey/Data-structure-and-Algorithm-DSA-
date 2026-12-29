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
        st.clear();
        for(int i=n-1; i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]) st.pop();
            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);   
        }

        int[] pge = new int[n];
        int[] nge = new int[n];
        st.clear();
        for(int i=0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()] <= arr[i]) st.pop();
            pge[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);  
        }
        st.clear();
        for(int i=n-1; i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()] < arr[i]) st.pop();
            nge[i] = st.isEmpty() ? n : st.peek();
            st.push(i);   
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