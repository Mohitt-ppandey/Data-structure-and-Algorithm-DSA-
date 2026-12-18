class Solution {
    static int mod = (int)1e9+7;
    public int numberOfGoodPartitions(int[] arr) {
        int n = arr.length;
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i=0; i<n; i++) map.put(arr[i] , i);
        int ans = 0;
        int i=0;
        while(i < n){
            int j = map.get(arr[i]);
            //if(i == j) i++;
            while(i <= j){
                if(i < n && map.get(arr[i]) > j) j = map.get(arr[i]);
                i++;
            }
            if(ans == 0) ans++;
            else ans = (ans * 2)%mod;
        }
        return ans;
    }
}