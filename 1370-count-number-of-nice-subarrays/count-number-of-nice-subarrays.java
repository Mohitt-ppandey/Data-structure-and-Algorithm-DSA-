class Solution {
    public int numberOfSubarrays(int[] arr, int k) {
        int n = arr.length;
        int ans = 0;
        int count = 0;
        int odd = 0;

        int i=0, j=0;
        while(j<n){
            if(arr[j]%2 != 0){
                count++;
                odd = 0;
            }
            while(count == k){
                odd++;
                if(arr[i]%2 != 0) count--;
                i++;
            }
            ans += odd;
            j++;
        }
        return ans;
    }
}