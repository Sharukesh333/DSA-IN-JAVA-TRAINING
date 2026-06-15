class Solution {
    public int helper(int n,int r,int[][] dp){
        
        if(r>n){
            return 0;
        }if(n==r||r==0){
            return 1;
        }
        if(dp[n][r]==-1){
            return dp[n][r]=helper(n-1,r-1,dp)+helper(n-1,r,dp);
        }else{
            return dp[n][r];
        }
    }
    public int nCr(int n, int r) {
        // code here
        int[][] dp=new int[n+1][r+1];
        for(int i=0;i<=n;i++)
            Arrays.fill(dp[i],-1);
            return helper(n,r,dp);
    }
}