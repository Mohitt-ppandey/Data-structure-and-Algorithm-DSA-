class Solution {
    public boolean isPrefixString(String s, String[] arr) {
        int n = arr.length;
        String str = "";
        for(int i=0; i<n; i++){
            str += arr[i];
            if(str.length() > s.length()) return false;
            if(s.equals(str)) return true;
        }
        return false;
    }
}