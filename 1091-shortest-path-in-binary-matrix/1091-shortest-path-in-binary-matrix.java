class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1) return -1;
        if(n==1) return 1;

        grid[0][0] = 1;

        int dir[][] = { {0, 1}, {1, 0}, {0, -1}, {-1, 0}, {-1, -1}, {1, 1}, {1, -1}, {-1, 1}};

        Queue<int[]> queue = new LinkedList<>();

        queue.offer(new int[]{0, 0, 1});

        while(!queue.isEmpty()){
            int[] temp = queue.poll();
            int r = temp[0];
            int c = temp[1];
            int dist = temp[2];

            for(int[] d: dir){
                int row = r+d[0], col = c+d[1];
                if(row<0 || row>=n || col<0 || col>=n || grid[row][col] != 0) continue;
                if(row==n-1 && col==n-1) return dist+1;
                grid[row][col] = 1;
                queue.offer(new int[] {row, col, dist+1});
            }
        }
        return -1;
    }
}