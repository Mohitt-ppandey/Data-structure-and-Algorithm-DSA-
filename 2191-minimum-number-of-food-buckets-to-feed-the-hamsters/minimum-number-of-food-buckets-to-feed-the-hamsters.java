class Solution {
    public int minimumBuckets(String str) {
        int n = str.length();
        int ans = 0;
        for(int i=0; i<n; i++){
            char ch = str.charAt(i);
            //if(i-1>=0 && str.charAt(i-1) == 'H' && i+1<n && str.charAt(i+1) == 'H') return -1;
            if(ch == 'H'){
                if(i+1<n && str.charAt(i+1) == '.'){
                    ans++;
                    i += 2;
                }else if(i-1>=0 && str.charAt(i-1) == '.') ans++;
                else return -1;
            }
        }
        return ans;
    }
}