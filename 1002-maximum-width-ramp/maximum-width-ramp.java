class Solution {
    public int maxWidthRamp(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<n; i++){
            if(st.isEmpty() || arr[st.peek()] >= arr[i]) st.push(i);
        }
        int ans = 0;
        for(int j=n-1; j>=0; j--){
            while(!st.isEmpty() && arr[st.peek()] <= arr[j]){
                int i = st.peek();
                ans = Math.max(ans , j-i);
                st.pop();
            }
            if(st.isEmpty()) return ans;
        }
        return ans;
    }
}