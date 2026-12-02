class Solution {
    public static class triplet{
        int i;
        int j;
        int time;
        triplet(int i , int j ,int time){
            this.i = i;
            this.j = j;
            this.time = time;
        }
    }
    public int orangesRotting(int[][] arr) {
        int n = arr.length , m = arr[0].length;
        Queue<triplet> q = new LinkedList<>();
        for (int i=0; i<n; i++){
            for (int j=0; j<m; j++){
                if (arr[i][j] == 2) q.add(new triplet(i , j , 0));
            }
        }
        int maxTime = 0;
        while (!q.isEmpty()){
            triplet top = q.remove();
            int i = top.i , j = top.j , time = top.time;
            maxTime = Math.max(maxTime , time);
            //up
            if (i-1>=0 && arr[i-1][j] == 1) {
                q.add(new triplet(i-1 , j , time+1));
                arr[i-1][j] = 2;
            }
            //down
            if (i+1<n && arr[i+1][j] == 1) {
                q.add(new triplet(i+1 , j , time+1));
                arr[i+1][j] = 2;
            }
            //left
            if (j-1>=0 && arr[i][j-1] == 1) {
                q.add(new triplet(i , j-1 , time+1));
                arr[i][j-1] = 2;
            }
            //right
            if (j+1<m && arr[i][j+1] == 1) {
                q.add(new triplet(i , j+1 , time+1));
                arr[i][j+1] = 2;
            }
        }
        for(int[] ele : arr){
            for (int el : ele) if (el == 1) return -1;
        }
        return maxTime;
    }
}