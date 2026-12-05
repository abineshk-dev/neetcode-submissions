class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();
        int minutes = 0;

        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 2) queue.offer(new int[]{i, j});
            }
        }

        while(!queue.isEmpty()) {
            int size = queue.size();
            boolean isRot = false;

            for(int i = 0; i < size; i++) {
                int[] cur = queue.poll();

                int x = cur[0];
                int y = cur[1];

                for(int[] dir : directions) {
                    int nx = x + dir[0];
                    int ny = y + dir[1];

                    if(nx >= 0 && nx < m && ny >= 0 && ny < n && grid[nx][ny] == 1) {
                        grid[nx][ny] = 2;
                        queue.offer(new int[]{nx, ny});
                        isRot = true;
                    }
                }
            }
            if(isRot) minutes++;
        }

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 1) return -1;
            }
        }

        return minutes;

    }
}
