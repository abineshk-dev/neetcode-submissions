class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q=new LinkedList<>();
        int[][] directions={{1,0},{-1,0},{0,1},{0,-1}};
        int m=grid.length;
        int n=grid[0].length;
        int minutes=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2) q.offer(new int[]{i,j});
            }
        }
        while(!q.isEmpty()){
            int size=q.size();
            boolean isRotten=false;
            for(int i=0;i<size;i++){
                int[] node=q.poll();
                int x=node[0];
                int y=node[1];
                for(int[] dir : directions){
                    int nx=dir[0]+x;
                    int ny=dir[1]+y;
                    if(nx>=0 && ny>=0 && nx<m && ny<n && grid[nx][ny]==1){
                        grid[nx][ny]=2;
                        q.offer(new int[]{nx,ny});
                        isRotten=true;
                    }
                }
            }
            if(isRotten)minutes++;
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1) return -1;
            }
        }
        return minutes;
    }
}
