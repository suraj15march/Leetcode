class Solution {
    void helper(int row, int col, char[][] grid) {
        int m = grid.length, n = grid[0].length;
        if(row>=m || col>=n || row<0 || col<0) return;
        if(grid[row][col] == '0' || grid[row][col] == '2') return;
        grid[row][col] = '2';
        helper(row+1, col, grid);
        helper(row-1, col, grid);
        helper(row, col+1, grid);
        helper(row, col-1, grid);

    }
    public int numIslands(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        int count = 0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == '1'){
                    helper(i, j, grid);
                    count++;
                }
            }
        }
        return count;
    }
}