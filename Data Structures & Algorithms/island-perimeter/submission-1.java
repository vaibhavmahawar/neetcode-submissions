class Solution {
    private int[][] grid;
    private boolean[][] visit;
    public int islandPerimeter(int[][] grid) {
        this.grid = grid;
        this.visit = new boolean[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    return dfs(i, j);
                }
            }
        }
        return 0;
    }
    private int dfs(int i, int j) {
        if (i < 0 || j < 0 || i >= grid.length
        || j >= grid[0].length || grid[i][j] == 0) {
            return 1;
        }
        if (visit[i][j]) {
            return 0;
        }
        visit[i][j] = true;
        int perimeter = dfs(i + 1, j);
        perimeter += dfs(i, j + 1);
        perimeter += dfs(i - 1, j);
        perimeter += dfs(i, j - 1);
        return perimeter;
    }
}