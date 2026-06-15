// class Solution {
//     public int totalPath(int i,int j,int m,int n,int[][] dp){
//         if(i==m||j==n){
//             return 0;
//         }if(i==m-1 && j==n-1){
//             return 1;
//         }
//         if(dp[i][j]==-1){
//             dp[i][j] = totalPath(i,j+1,m,n,dp)+totalPath(i+1,j,m,n,dp);
            
//         }else{
//             return dp[i][j];
//         }
//         return dp[i][j];
//     }
//     public int numberOfPaths(int m, int n) {
//         int[][] dp=new int[m+1][n+1];
//         for(int i=0;i<=m;i++){
//             Arrays.fill(dp[i],-1);
//         }
//         return totalPath(0,0,m,n,dp);
//     }
// }


class Solution{
    public int numberOfPaths(int m, int n) {
        int[][] dp=new int[m][n];
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                if(i==m-1 || j==n-1){
                    dp[i][j]=1;
                }else{
                    dp[i][j]=dp[i+1][j]+dp[i][j+1];
                }
            }
        }
        return dp[0][0];
           
    }

}
