class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int n = maze.length, m = maze[0].length;

        int[][] dir = {
            {0, -1},
            {0, 1},
            {1, 0},
            {-1, 0}
        };
        
        Queue<int[]>queue = new LinkedList<>();

        queue.offer(new int[]{entrance[0], entrance[1], 1});

        maze[entrance[0]][entrance[1]] = '+';

        while(!queue.isEmpty()){
            int[] temp = queue.poll();
            for(int[]d: dir){
                int row = temp[0]+d[0];
                int col = temp[1]+d[1];
                int dist = temp[2];
                if(row<0 || row>=n || col<0 || col>=m || maze[row][col] != '.') continue;
                if(row == 0 || col == 0 || row == n-1 || col == m-1) return dist;
                queue.offer(new int[]{row, col, 1+dist});
                maze[row][col] = '+';
            }
        }
        return -1;
    }
}