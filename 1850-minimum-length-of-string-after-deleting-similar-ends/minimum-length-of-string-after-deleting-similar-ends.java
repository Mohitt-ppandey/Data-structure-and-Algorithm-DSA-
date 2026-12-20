class Solution {
    public int minimumLength(String s) {
        int n = s.length();
        if(s.charAt(0) != s.charAt(n-1)) return n;
        int i=0 , j=n-1;
        while(i<j){
            if(s.charAt(i) == s.charAt(j)){
                char ch = s.charAt(i);
                while (i <= j && s.charAt(i) == ch) i++;
                while (i <= j && s.charAt(j) == ch) j--;
            } else break;
        }
        return j-i+1;
    }
}