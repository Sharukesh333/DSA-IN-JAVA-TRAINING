 class Solution {
     public int totalpath(int i,int j,int m,int n,int[][] grid,int[][]dp){
         if(i==m||j==n||grid[i][j]==1){
             return 0;
         }
         if(i==m-1 && j==n-1){
             return 1;
        }
         int left=0;
         int down=0;
         if(dp[i][j]==-1){
         if(j+1< n && grid[i][j+1] == 0){
             left=totalpath(i,j+1,m,n,grid,dp);
         }
         if(i+1< m && grid [i+1][j]==0){
             down=totalpath(i+1,j,m,n,grid,dp);
         }
         return dp[i][j]=left+down;
         }
         return dp[i][j];
     }
     public int uniquePaths(int[][] grid) {


         // code here
         int m=grid.length;
         int n=grid[0].length;
         int[][] dp=new int[m][n];
         for(int i=0;i<m;i++){
             Arrays.fill(dp[i],-1);
         }
         return totalpath(0,0,m,n,grid,dp);
     }
 };


