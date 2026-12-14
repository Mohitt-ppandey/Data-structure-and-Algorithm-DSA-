class Solution {
    public int minPairSum(int[] arr) {
        int n = arr.length;
        Arrays.sort(arr);
        int ans = Integer.MIN_VALUE;
        int i = 0 , j = n-1;
        while(i<j){
            ans = Math.max(ans , arr[i]+arr[j]);
            i++;
            j--;
        }
        return ans;
    }
}