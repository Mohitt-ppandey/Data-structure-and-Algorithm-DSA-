class Solution {
    public int numberOfSubarrays(int[] arr, int k) {
        int n = arr.length;
        HashMap<Integer , Integer> map = new HashMap<>();
        map.put(0 , 1);
        int count = 0;
        int ans = 0;
        for(int i=0; i<n; i++){
            if(arr[i]%2 != 0) count++;
            if(map.containsKey(count-k)) ans += map.get(count-k);
            map.put(count , map.getOrDefault(count , 0)+1);
        }
        return ans;
    }
}