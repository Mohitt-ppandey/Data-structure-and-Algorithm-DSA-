public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1 , high = n , idx = 1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(isBadVersion(mid) == false) low = mid+1;
            else {
                idx = mid;
                high = mid-1;
            }
        }
        return idx;
    }
}