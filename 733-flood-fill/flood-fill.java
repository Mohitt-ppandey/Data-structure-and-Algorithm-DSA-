class Solution {
    public int[][] floodFill(int[][] arr, int sr, int sc, int color) {
        if(arr[sr][sc] == color) return arr;
        dfs(sr , sc , arr , color , arr[sr][sc]);
        return arr;
    }
    public void dfs(int i , int j , int[][] arr , int color , int color2){
        //int x = arr[i][j];
        arr[i][j] = color;
        int[] dx = {0, 1, -1, 0};
        int[] dy = {1, 0, 0, -1};
        for(int k=0; k<4; k++){
            int ni = i+dx[k];
            int nj = j+dy[k];
            if(ni>=0 && ni<arr.length && nj >=0 && nj <arr[0].length && arr[ni][nj] == color2){
                arr[ni][nj] = color;
                dfs(ni , nj , arr , color , color2);
            }
        }
    }
}