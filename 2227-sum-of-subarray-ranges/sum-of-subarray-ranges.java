class Solution {
    public long subArrayRanges(int[] arr) {
        int n = arr.length;
        long ans = 0;
        for(int i=0; i<n; i++){
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;;
            for(int j=i; j<n; j++){
                min = Math.min(min , arr[j]);
                max = Math.max(max , arr[j]);
                ans += (max - min);
            }
        }
        return ans;
    }
}