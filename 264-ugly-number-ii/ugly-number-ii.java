class Solution {
    public int nthUglyNumber(int n) {
        int[] ans = new int[n+1];
        int i2 = 1 , i3 = 1 , i5 = 1;
        ans[1] = 1;
        for(int i=2; i<=n; i++){
            int a = ans[i2] * 2;
            int b = ans[i3] * 3;
            int c = ans[i5] * 5;
            int min = Math.min(a , Math.min(b , c));
            ans[i] = min;
            if(min == a) i2++;
            if(min == b) i3++;
            if(min == c) i5++;
        }
        return ans[n];
    }
}