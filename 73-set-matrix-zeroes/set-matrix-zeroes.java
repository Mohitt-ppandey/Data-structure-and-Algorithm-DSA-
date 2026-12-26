class Solution {
    class pair {
        int i;
        int j;
        pair(int i , int j){
            this.i = i;
            this.j  = j;
        }
    }
    public void setZeroes(int[][] arr) {
        int n = arr.length;
        int m = arr[0].length;
        Set<pair> set = new HashSet<>();
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++) if(arr[i][j] == 0) set.add(new pair(i , j));
        }
        for(pair ele : set){
            int i = ele.i;
            for(int k=0; k<m; k++) arr[i][k] = 0;
            int j = ele.j;
            for(int k=0; k<n; k++) arr[k][j] = 0;
        }
    }
}