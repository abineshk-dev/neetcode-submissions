class Solution {
    char[][] grid;
    String s;
    int m;
    int n;
    public boolean exist(char[][] board, String word) {
        m = board.length;
        n = board[0].length;
        grid = board;
        s = word;
        for(int i = 0; i < m; i++){
            for( int j = 0; j < n; j++){
                if (dfs(i, j, 0)) return true;
            }
        }
        return false;
    }
    boolean dfs(int i , int j, int index){
        if(index == s.length()) return true;
        if(i < 0 || j < 0 || i >= m || j >= n || grid[i][j] != s.charAt(index)){
            return false;
        }
        char temp = grid[i][j];
        grid[i][j] = '*';
        boolean res = dfs(i + 1, j , index + 1) ||
                        dfs(i - 1, j , index + 1) ||
                        dfs(i, j + 1 , index + 1) ||
                        dfs(i, j - 1 , index + 1);
        grid[i][j] = temp;
        return res;
    }
}
