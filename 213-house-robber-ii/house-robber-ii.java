class Solution {
    public int rob(int[] arr) {
        int n = arr.length;
        if(n == 1) return arr[0];
        int[] dp1 = new int[n];
        int[] dp2 = new int[n];
        Arrays.fill(dp1 , -1);
        Arrays.fill(dp2 , -1);
        return Math.max(max(0 , n-1 , arr , dp1) , max(1 , n , arr , dp2));
    }
    public int max(int i , int n , int[] arr , int[] dp){
        if(i >= n) return 0;
        if(dp[i] != -1) return dp[i];
        int skip = max(i+1 , n , arr , dp);
        int pick = arr[i] + max(i+2 , n , arr , dp);
        return dp[i] = Math.max(pick , skip);
    }
}