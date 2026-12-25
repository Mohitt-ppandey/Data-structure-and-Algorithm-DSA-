class Solution {
    public int[] findEvenNumbers(int[] arr) {
        int n = arr.length;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                for(int k=0; k<n; k++){
                    if(i == j || j == k || i == k) continue;
                    int x = (arr[i]*100 + arr[j]*10 + arr[k]);
                    if(x >= 100 && x%2 == 0) set.add(x);
                }
            }
        }
        int[] ans = new int[set.size()];
        int i = 0;
        for(int ele : set) ans[i++] = ele;
        Arrays.sort(ans);
        return ans;
    }
}