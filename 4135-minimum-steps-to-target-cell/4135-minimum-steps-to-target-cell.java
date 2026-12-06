class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length;
        int n = grid[0].length;
        int tr = target[0];
        int tc = target[1];

        Queue<int[]> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[m][n];

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                boolean canEnter = false;

                if (r == 0 && (grid[r][c] & 1) != 0)
                    canEnter = true;
                if (r == m - 1 && (grid[r][c] & 4) != 0)
                    canEnter = true;
                if (c == 0 && (grid[r][c] & 8) != 0)
                    canEnter = true;
                if (c == n - 1 && (grid[r][c] & 2) != 0)
                    canEnter = true;

                if (canEnter) {
                    if (tr == r && tc == c)
                        return 1;
                    visited[r][c] = true;
                    queue.offer(new int[] { r, c, 1 });
                }
            }
        }

        int dirs[][] = {
                { -1, 0, 1 },
                { 0, 1, 2 },
                { 1, 0, 4 },
                { 0, -1, 8 }
        };

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];
            int steps = curr[2];

            for (int[] d : dirs) {
                if ((grid[r][c] & d[2]) != 0) {
                    int nr = r + d[0];
                    int nc = c + d[1];

                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && !visited[nr][nc]) {
                        if (nr == tr && nc == tc) {
                            return steps + 1;
                        }
                        visited[nr][nc] = true;
                        queue.offer(new int[] { nr, nc, steps + 1 });
                    }
                }
            }
        }

        return -1;
    }
}
