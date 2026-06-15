// User function Template for Java

class Solution {
    public static long helper(int N,long[] dp){
        if(N<=3){
            return 1;
        }
        if(dp[N]==-1)
         return dp[N]= helper(N-1,dp)+helper(N-4,dp);
         else
         return dp[N];
        
    }
    static long arrangeTiles(int N) {
        // code here
        long[]dp=new long[N+1];
        Arrays.fill(dp,-1);
        return helper(N,dp);
    }
}
