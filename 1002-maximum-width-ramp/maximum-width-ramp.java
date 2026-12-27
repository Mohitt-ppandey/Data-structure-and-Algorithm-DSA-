class Solution {
    public int maxWidthRamp(int[] arr) {
        int n = arr.length;
        int[] suffixMax = new int[n];
        suffixMax[n-1] = arr[n-1];
        for(int i=n-2; i>=0; i--) suffixMax[i] = Math.max(suffixMax[i+1] , arr[i]);
        int ans = 0;
        for(int i=0; i<n; i++){
            for(int j=i; j<n; j++){
                if(arr[i] <= suffixMax[j]) ans = Math.max(ans , j-i);
                else break;
            }
        }
        return ans;
    }
}