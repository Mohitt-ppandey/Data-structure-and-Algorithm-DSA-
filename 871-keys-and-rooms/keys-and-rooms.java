class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> adj) {
        int n = adj.size();
        boolean[] ans = new boolean[n];
        bfs(ans , adj);
        for(int i=0; i<n; i++) if(ans[i] == false) return false;
        return true;
    }
    public void bfs(boolean[] ans , List<List<Integer>> adj){
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        ans[0] = true;
        while(!q.isEmpty()){
            int top = q.remove();
            for(int ele : adj.get(top)) {
                if(!ans[ele]){
                    q.add(ele);
                    ans[ele] = true;
                }
            }
        }
    }
}