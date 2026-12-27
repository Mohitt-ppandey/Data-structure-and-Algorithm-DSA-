class Solution {
    class pair{
        int day;
        int x;
        pair(int day , int x){
            this.day = day;
            this.x = x;
        }
    }
    public int[] dailyTemperatures(int[] temp) {
        int n = temp.length;
        int[] ans = new int[n];
        Stack<pair> st = new Stack<>();
        st.push(new pair(temp[n-1] , 0));
        for(int i=n-2; i>=0; i--){
            int count = 1;
            while(!st.isEmpty() && st.peek().day <= temp[i]){
                count += st.peek().x;
                st.pop();
            }
            if(st.isEmpty()){
                ans[i] = 0;
                st.push(new pair(temp[i] , 0));
            }else {
                ans[i] = count;
                st.push(new pair(temp[i] , count));
            }
        }
        return ans;
    }
}