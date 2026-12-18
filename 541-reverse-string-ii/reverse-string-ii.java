class Solution {
    public String reverseStr(String s, int k) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        int i = 0, j = k;
        while (i < n && j <= n) {
            StringBuilder temp = new StringBuilder();
            temp.append(s.substring(i , j));
            sb.append(temp.reverse());
            i += 2 * k;
            if(i < n) sb.append(s.substring(j, i));
            else sb.append(s.substring(j , n));
            j = i + k;
        }
        if (i < n) {
            StringBuilder temp = new StringBuilder();
            temp.append(s.substring(i , n));
            sb.append(temp.reverse());
        }
        return sb.toString();
    }
}