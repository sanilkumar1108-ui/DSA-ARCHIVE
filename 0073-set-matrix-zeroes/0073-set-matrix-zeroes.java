class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length; //row
        int n = matrix[0].length; //col
        boolean vis[][] = new boolean[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(!vis[i][j] && matrix[i][j] == 0){
                    vis[i][j] = true;
                    fill(matrix, i, j, vis);
                }
                vis[i][j] = true;
            }
        }
    }

    private void fill(int[][] matrix, int row, int col, boolean[][] vis){
        int m = matrix.length; //row
        int n = matrix[0].length; //col
        for(int i = 0; i < n; i++){
            if(matrix[row][i] != 0){
                vis[row][i] = true;
                matrix[row][i] = 0;
            }
        }
        for(int i = 0; i < m; i++){
            if(matrix[i][col] != 0){
                vis[i][col] = true;
                matrix[i][col] = 0;
            }
        }   
    }
}