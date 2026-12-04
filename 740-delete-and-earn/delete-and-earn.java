class Solution {
    static long[] dp;
    public int deleteAndEarn(int[] arr) {
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        for(int i=0; i<n; i++) max = Math.max(max , arr[i]);
        int[] freq = new int[max+1];
        for(int i=0; i<n; i++) freq[arr[i]]++;
        dp = new long[max+1];
        Arrays.fill(dp , -1);
        return (int) maxPoints(0 , freq);
    }
    public long maxPoints(int i , int[] arr){
        if(i >= arr.length) return 0;
        if(dp[i] != -1) return dp[i];
        long skip = maxPoints(i+1 , arr);
        long pick = i * arr[i] + maxPoints(i+2 , arr);
        return dp[i] = Math.max(skip , pick);
    }
}