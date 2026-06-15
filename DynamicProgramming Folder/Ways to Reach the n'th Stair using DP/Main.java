class Solution {
    int helper(int n,int[] dp){
        // your code hereclass Solution {
        if(n==1 ||n==2){
            return n;
        }
        if(dp[n]==-1){
            dp[n]=helper(n-1,dp)+helper(n-2,dp);
        }
        else{
            return dp[n];
        }
        return dp[n];
    }
    int countWays(int n){
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        return helper(n,dp);
    }
}


