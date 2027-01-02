class Solution {
    public int[] asteroidCollision(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for(int ele : arr){
            if(!st.isEmpty() && st.peek() > 0 && ele < 0){
                int x = Math.abs(ele);
                while (!st.isEmpty() && st.peek() > 0 && x > st.peek()) st.pop();
                if (!st.isEmpty() && st.peek() > 0) {
                    int sum = st.peek() + ele;
                    if (sum > 0) continue;
                    if (sum == 0) {
                        st.pop();
                        continue;
                    }
                }
                st.push(ele); 
            } else st.push(ele);
        }
        int[] ans = new int[st.size()];
        for(int i=ans.length-1; i>=0; i--) ans[i] = st.pop();
        return ans;
    }
}