class Solution {
    public boolean isBipartite(int[][] arr) {
        int n = arr.length;
        int[] visit = new int[n];
        Arrays.fill(visit , -1);
        for(int i=0; i<n; i++){
            if(visit[i] == -1) {
                if(!bfs(i , visit , arr)) return false;
            }
        }
        return true;
    }
    public boolean bfs(int i , int[] visit , int[][] arr){
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        visit[i] = 0;
        while(!q.isEmpty()){
            int top = q.remove();
            if(visit[top] == 0){
                for(int ele : arr[top]){
                    if(visit[ele] == 0) return false;
                    if(visit[ele] == -1){
                        q.add(ele);
                        visit[ele] = 1;
                    }
                }
            }else if(visit[top] == 1){
                for(int ele : arr[top]){
                    if(visit[ele] == 1) return false;
                    if(visit[ele] == -1){
                        q.add(ele);
                        visit[ele] = 0;
                    }
                }
            }
        }
        return true;
    }
}