class Solution {
    static int max;
    public int maxAreaOfIsland(int[][] arr) {
        int n = arr.length;
        int m = arr[0].length;
        int ans = 0;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(arr[i][j] == 1){
                    dfs(i , j , arr);
                    ans = Math.max(ans , max);
                    max = 0;
                }
            }
        }
        return ans;
    }
    public void dfs(int i , int j , int[][] arr){
        if(i<0 || i>=arr.length || j<0 || j>= arr[0].length || arr[i][j] == 0) return;
        max++;
        arr[i][j] = 0;
        dfs(i+1 , j , arr);
        dfs(i-1 , j , arr);
        dfs(i , j+1 , arr);
        dfs(i , j-1 , arr);
    }
}