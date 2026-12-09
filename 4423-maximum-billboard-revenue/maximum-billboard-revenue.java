class Solution {
    static long ans;
    public long maxRevenue(int[] pos, int[] rev, int gap, int boost) {
        int n = pos.length;
        long[] prefixRev = new long[n];
        prefixRev[0] = rev[0];
        for(int i=1; i<n; i++){
            int idx = bsl(i , pos , (long)pos[i]-gap);
            long pick = rev[i] + ((idx == -1) ? 0 : prefixRev[idx]);
            long skip = prefixRev[i-1];
            prefixRev[i] = Math.max(pick , skip);
        }
        long[] suffixRev = new long[n];
        suffixRev[n-1] = rev[n-1];
        for(int i=n-2; i>=0; i--){
            int idx = bsr(i , pos , (long)pos[i]+gap);
            long pick = rev[i] + ((idx == -1) ? 0 : suffixRev[idx]);
            long skip = suffixRev[i+1];
            suffixRev[i] = Math.max(pick , skip);
        }
        ans = suffixRev[0];
        
        for(int i=0; i<n; i++){
            int x = bsl(i , pos , (long)pos[i]-(2*gap));
            int y = bsr(i , pos , (long)pos[i]+(2*gap));
            long left = (x == -1 ? 0 : prefixRev[x]);
            long right = (y == -1 ? 0 : suffixRev[y]);
            long total = (long) boost*rev[i] + left + right;
            ans = Math.max(ans , total);
        }
        return ans;
    }
    public int bsl(int last , int[] arr , long target){
        int low = 0 , high = last-1 , idx = -1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(arr[mid]<=target){
                idx = mid;
                low = mid + 1;
            }else high = mid - 1;
        }
        return idx;
    }
    public int bsr(int start , int[] arr , long target){
        int low = start+1 , high = arr.length-1 , idx = -1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(arr[mid] >= target){
                idx = mid;
                high = mid-1;
            }else low = mid + 1;
        }
        return idx;
    }
}