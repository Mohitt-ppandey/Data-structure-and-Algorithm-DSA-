class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> list) {
        int n = list.size();
        int[] freq = new int[101];
        for(int i=0; i<n; i++) freq[list.get(i)]++;
        List<Integer> ans = new ArrayList<>();
        for(int i=1; i<=100; i++) if(freq[i] != 0 && freq[i]%2 !=0) ans.add(i);
        return ans;
    }
}