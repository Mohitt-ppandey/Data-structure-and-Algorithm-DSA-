class Solution {
    static int[] dp;
    public int rob(int[] arr) {
        int n = arr.length;
        dp = new int[n];
        Arrays.fill(dp , -1);
        return maxRob(0 , arr);
    }
    public int maxRob(int i , int[] arr){
        if(i >= arr.length) return 0;
        if(dp[i] != -1) return dp[i];
        int skip = maxRob(i+1 , arr);
        int pick = arr[i] + maxRob(i+2 , arr);
        return dp[i] = Math.max(skip , pick); 
    }
}