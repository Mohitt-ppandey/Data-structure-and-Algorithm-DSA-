class Solution {
    public int numIslands(char[][] arr) {
        int n = arr.length;
        int m = arr[0].length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j] == '1') {
                    count++;
                    dfs(i, j, arr);
                }
            }
        }
        return count;
    }
    public void dfs(int i , int j , char[][] arr){
        if(i<0 || i>=arr.length || j<0 || j>=arr[0].length || arr[i][j] == '0') return;
        arr[i][j] = '0';
        dfs(i+1 , j , arr);
        dfs(i-1 , j , arr);
        dfs(i , j+1 , arr);
        dfs(i , j-1 , arr);
    }
}