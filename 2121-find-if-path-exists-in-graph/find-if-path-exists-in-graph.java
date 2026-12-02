class Solution {
    public boolean validPath(int n, int[][] edges, int src, int dest) {
        int m = edges.length;
        boolean[] vist = new boolean[n+1];
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++) adj.add(new ArrayList<>());
        for(int i=0; i<m; i++){
           int u = edges[i][0];
           int v = edges[i][1];
           adj.get(u).add(v);
           adj.get(v).add(u);
        }
        return dfs(src , dest , vist , adj);
    }
    public boolean dfs(int src , int dest , boolean[] visit , List<List<Integer>> adj){
        if(src == dest) return true;
        visit[src] = true;
        for(int ele : adj.get(src)){
            if(!visit[ele]) if(dfs(ele , dest , visit , adj)) return true;;
        }
        return false;
    }
    public boolean bfs(int src , int dest , boolean[] vist , List<List<Integer>> adj){
        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        vist[src] = true;
        while(!q.isEmpty()){
            int top = q.remove();
            if(vist[dest]) return true;
            for(int ele : adj.get(top)) {
                if(!vist[ele]){
                    q.add(ele);
                    vist[ele] = true;
                }
            }
        }   
        return false; 
    }
}