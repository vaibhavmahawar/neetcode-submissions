class Solution {
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }
        int rows = grid.length, cols = grid[0].length;
        Set<String> visit = new HashSet<>();
        int islands = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1' && !visit.contains(r + "," + c)) {
                    bfs(r, c, grid, visit, rows, cols);
                    islands++;
                }
            }
        }
        return islands;
    }
    private void bfs(int r, int c, char[][] grid, Set<String> visit, int rows, int cols) {
        Queue<int[]> q = new LinkedList<>();
        visit.add(r + "," + c);
        q.add(new int[]{r, c});
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int row = curr[0];
            int col = curr[1];
            for (int[] dir : directions) {
                int nr = row + dir[0];
                int nc = col + dir[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols &&
                    grid[nr][nc] == '1' && !visit.contains(nr + "," + nc)) {
                    q.add(new int[]{nr, nc});
                    visit.add(nr + "," + nc);
                }
            }
        }
    }
}