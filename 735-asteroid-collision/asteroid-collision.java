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
        int i = 0;
        while(!st.isEmpty()) ans[i++] = st.pop();
        reverse(ans);
        return ans;
    }
    public static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}