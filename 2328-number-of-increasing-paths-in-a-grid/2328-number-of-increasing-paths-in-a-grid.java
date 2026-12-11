class Solution {
    private final int[][] dirs = {{0 ,1}, {1, 0}, {0, -1}, {-1, 0}};
    int MOD = (int)(1e9+7);
    public int countPaths(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] cache = new int[m][n];
        int pathCount = m * n;

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                pathCount = (pathCount + dfs(grid, i, j, m, n, cache)) % MOD;
            }
        }

        return pathCount;
    }

    private int dfs(int[][] grid, int x, int y, int m, int n, int[][] cache) {
        if(cache[x][y] != 0) return cache[x][y];

        int path = 0;
        for(int[] dir : dirs) {
            int nx = x + dir[0];
            int ny = y + dir[1];
            if(nx < 0 || nx >= m || ny < 0 || ny >= n) continue;
            if (grid[nx][ny] <= grid[x][y]) continue;   

            path += 1 + dfs(grid, nx, ny, m, n, cache) % MOD;
        }

        return cache[x][y] = path % MOD;
    }

}