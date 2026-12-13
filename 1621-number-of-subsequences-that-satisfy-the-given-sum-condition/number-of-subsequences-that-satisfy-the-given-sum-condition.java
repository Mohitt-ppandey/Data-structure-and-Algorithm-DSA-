class Solution {
    public int numSubseq(int[] arr, int target) {
        int n = arr.length;
        Arrays.sort(arr);
        int mod = (int) 1e9+7;

        int[] pow2 = new int[n];
        pow2[0] = 1;
        for (int k = 1; k < n; k++) pow2[k] = (pow2[k - 1] * 2) % mod;

        int ans = 0;
        int i = 0 , j = n-1;
        while(i <= j){
            int sum = arr[i]+arr[j];
            if(sum > target) j--;
            else{
                ans = (ans + pow2[j-i])%mod;
                i++;
            }
        }
        return ans;
    }
}