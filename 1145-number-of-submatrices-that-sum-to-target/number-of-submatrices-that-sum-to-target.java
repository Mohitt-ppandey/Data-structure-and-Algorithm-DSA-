class Solution {
    public int numSubmatrixSumTarget(int[][] arr, int k) {
        int n = arr.length;
        int m = arr[0].length;
        for(int i=0; i<n; i++){
            for(int j=1; j<m; j++) arr[i][j] += arr[i][j-1];
        }
        int ans = 0;
        for(int col=0; col<m; col++){

            for(int j=col; j<m; j++){
                HashMap<Integer , Integer> map = new HashMap<>();
                map.put(0 , 1);
                int sum = 0;
                for(int i=0; i<n; i++){
                    sum += arr[i][j] - (col > 0 ? arr[i][col-1] : 0);
                    ans += map.getOrDefault(sum-k , 0);
                    map.put(sum , map.getOrDefault(sum , 0)+1);
                }
            }
        }
        return ans;
    }
}