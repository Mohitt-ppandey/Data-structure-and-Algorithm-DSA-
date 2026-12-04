class Solution {
    public String gcdOfStrings(String str1, String str2) {
        int a = str1.length() , b = str2.length();
        if(!((str1+str2).equals(str2+str1))) return "";
        int n = gcd(a , b);
        return str1.substring(0 , n);
    }
    public int gcd(int a , int b){
        while(b != 0){
            int x = b;
            b = a%b;
            a = x;
        }
        return a;
    }
}