class Solution {
    static int coinChange(int[] coins, int n, int sum, int[][] dp) {
        if (sum == 0){ 
            return 1;
        }
        if (n == 0){ 
            return 0;
        }
        int takeCoin = 0, notTakeCoin = 0;
        if(dp[n][sum] == -1){
            if(coins[n-1] <= sum){
                takeCoin = coinChange(coins, n, sum-coins[n-1], dp);
            }
            notTakeCoin = coinChange(coins, n-1, sum, dp);
            dp[n][sum] = takeCoin + notTakeCoin ; 
        }else{
            return dp[n][sum];
        }
        return dp[n][sum];
    }
    public int count(int coins[], int sum) {
        // code here.
        int n = coins.length;
        int[][] dp = new int[n+1][sum+1];
        for(int i=0;i<=n;i++){
            Arrays.fill(dp[i],-1);
        }
        return coinChange(coins, coins.length, sum, dp);
    }
}