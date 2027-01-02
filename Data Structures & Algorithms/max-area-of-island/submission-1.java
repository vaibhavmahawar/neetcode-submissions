class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        Set<String> visit = new HashSet<>();
        int area = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                area = Math.max(area, dfs(grid, r, c, visit, rows, cols));
            }
        }
        return area;
    }
    private int dfs(int[][] grid, int r, int c, Set<String> visit, int rows, int cols) {
        if (r < 0 || c < 0 || r >= rows || c >= cols ||
            grid[r][c] == 0 || visit.contains(r + "," + c)) {
            return 0;
        }
        visit.add(r + "," + c);
        return 1 + dfs(grid, r + 1, c, visit, rows, cols)
                 + dfs(grid, r - 1, c, visit, rows, cols)
                 + dfs(grid, r, c + 1, visit, rows, cols)
                 + dfs(grid, r, c - 1, visit, rows, cols);
    }
}