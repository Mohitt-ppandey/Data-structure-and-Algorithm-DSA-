class Solution {
    public int[] decrypt(int[] arr, int k) {
        int n = arr.length;
        int sum = 0;
        if(k == 0){
            Arrays.fill(arr , 0);
            return arr;
        }
        else if(k > 0){
            int[] ans = new int[n];
            int i = 1 , j = 0;
            while(k != 0) {
                sum += arr[++j];
                k--;
            }
            for(int x = 0; x<n; x++){
                ans[x] = sum;
                if(i != n) sum -= arr[i++];
                j = (j == n-1) ? j = 0 : j+1;
                sum += arr[j];
            }    
            return ans;
        }
        else{
            k = Math.abs(k);
            int[] ans = new int[n];
            int i = n-2 , j = n-1;
            while(k != 0) {
                sum += arr[--j];
                k--;
            }
            for(int x=n-1; x>=0; x--){
                ans[x] = sum;
                if(i != -1)sum -= arr[i--];
                j = (j == 0) ? n-1 : j-1;
                sum += arr[j];
            }    
            return ans;
        }
    }
}