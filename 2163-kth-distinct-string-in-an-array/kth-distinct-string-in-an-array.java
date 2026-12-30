class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        Map<String , Integer> map = new HashMap<>();
        for(String str : arr) map.put(str , map.getOrDefault(str , 0)+1);
        for(int i=0; i<n && k>=1; i++){
            if(map.get(arr[i]) == 1 && k == 1) return arr[i];
            if(map.get(arr[i]) == 1) k--;
        }
        return "";
    }
}