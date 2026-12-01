class Solution {
    class Pair {
        int i;
        int j;
        Pair(int i, int j) {
            this.i = i;
            this.j = j;
        }
    }
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    bfs(i, j, grid);
                }
            }
        }
        return count;
    }

    public void bfs(int a, int b, char[][] arr) {
        int n = arr.length;
        int m = arr[0].length;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(a, b));
        arr[a][b] = '0';
        while (!q.isEmpty()) {
            Pair top = q.remove();
            int i = top.i;
            int j = top.j;
            if (i > 0 && arr[i - 1][j] == '1') {
                q.add(new Pair(i - 1, j));
                arr[i - 1][j] = '0';
            }
            if (i < n - 1 && arr[i + 1][j] == '1') {
                q.add(new Pair(i + 1, j));
                arr[i + 1][j] = '0';
            }
            if (j > 0 && arr[i][j - 1] == '1') {
                q.add(new Pair(i, j - 1));
                arr[i][j - 1] = '0';
            }
            if (j < m - 1 && arr[i][j + 1] == '1') {
                q.add(new Pair(i, j + 1));
                arr[i][j + 1] = '0';
            }
        }
    }
}