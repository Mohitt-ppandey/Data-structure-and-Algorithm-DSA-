class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        if (m > n) return false;
        HashMap<Character, Integer> map = new HashMap<>();
        HashMap<Character, Integer> mp = new HashMap<>();
        for (int i = 0; i < m; i++) {
            map.put(s1.charAt(i), map.getOrDefault(s1.charAt(i), 0) + 1);
            mp.put(s2.charAt(i), mp.getOrDefault(s2.charAt(i), 0) + 1);
        }
        if (map.equals(mp)) return true;
        int i=0 , j=m;
        while(j<n){
            char ch = s2.charAt(j);
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);
            char ch1 = s2.charAt(i);
            mp.put(ch1, mp.get(ch1) - 1);
            if (mp.get(ch1) == 0) mp.remove(ch1); 
            if (map.equals(mp)) return true;
            i++;
            j++;
        }
        return false;
    }
}