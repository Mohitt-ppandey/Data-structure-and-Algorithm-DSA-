class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[] c1 = new int[26];
        for(int i=0; i<n; i++){
            int idx1 = s1.charAt(i)-'a';
            c1[idx1]++;
        }
        int i=0 , j=0;
        while(j<m){
            int idx = s2.charAt(j)-'a';
            c1[idx]--;
            if(j-i+1 == n){
                boolean flag = true;
                for(int ele : c1) {
                    if(ele != 0){
                        flag = false;
                        break;
                    }
                }  
                if(flag) return true;  
                c1[s2.charAt(i++)-'a']++;
            }
            j++;
        }
        return false;
    }
}