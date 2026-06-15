// User function Template for Java

class Solution {
    public int helper(int n,int[] dp){
        if(n==1||n==2){
            return n;
        }
        if(dp[n]==-1){
            return dp[n]=helper(n-1,dp)+(n-1)*helper(n-2,dp);
        }
        else{
            return dp[n];
        }
        
    }
    public long countFriendsPairings(int n) {
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        return helper(n,dp);
    }
}
