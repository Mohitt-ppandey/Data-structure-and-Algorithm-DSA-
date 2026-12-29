class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        int n = pushed.length;
        Stack<Integer> st = new Stack<>();
        int j = 0;
        for(int ele : pushed){
            st.push(ele);
            while(!st.isEmpty() && st.peek() == popped[j]) {
                st.pop();
                j++;
            }
        }
        while(j<n) {
            if(st.peek() == popped[j]) st.pop();
            else return false;
            j++;
        }
        return true;
    }
}