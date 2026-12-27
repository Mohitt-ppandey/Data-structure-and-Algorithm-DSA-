class Solution {
    // class pair{
    //     int day;
    //     int x;
    //     pair(int day , int x){
    //         this.day = day;
    //         this.x = x;
    //     }
    // }
    public int[] dailyTemperatures(int[] temp) {
        int n = temp.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();
        st.push(n-1);
        for(int i=n-2; i>=0; i--){
            while(!st.isEmpty() && temp[st.peek()] <= temp[i]) st.pop();
            if(!st.isEmpty()) ans[i] = st.peek()-i;
            st.push(i);
        }
        return ans;
    }
}