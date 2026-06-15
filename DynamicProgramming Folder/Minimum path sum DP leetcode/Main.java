class Solution {
public int totalpath(int i,int j,int m,int n,int[][] grid,int[][] dp){
         if(i==m||j==n){
            return Integer.MAX_VALUE;
         }
         if(i==m-1 && j==n-1){
             return grid[i][j];
        }
        if(dp[i][j]==-1){
         int left=Integer.MAX_VALUE;
         int down=Integer.MAX_VALUE;
         if(j+1< n){
             left=grid[i][j] + totalpath(i,j+1,m,n,grid,dp);
         }
         if(i+1< m){
             down=grid[i][j] + totalpath(i+1,j,m,n,grid,dp);
         }
         return dp[i][j]= Math.min(left,down);
        }
        return dp[i][j];
        
     }
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][]dp=new int[m][n];
          for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = -1;
            }
        }
         return totalpath(0,0,m,n,grid,dp);
     }
 };


