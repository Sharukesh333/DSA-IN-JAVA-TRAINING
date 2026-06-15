class Solution {
     public int ZOKnapsack(int w, int val[], int wt[], int n, int dp[][]){
        if(w==0||n==0){
            return 0;
        }
        int taken=0;
        if(dp[n][w]==-1){
        if(wt[n-1]<=w){
           dp[n][w] =Math.max(val[n-1] + ZOKnapsack(w-wt[n-1],val,wt,n,dp), 
           ZOKnapsack(w,val,wt,n-1,dp));
           }
           else{
               dp[n][w] =ZOKnapsack(w,val,wt,n-1,dp);
           }
        }
        else{
            return dp[n][w];
        }
        return dp[n][w];
        
    }
        public int knapSack(int val[], int wt[], int capacity) {
        int n = val.length; 
        int dp[][]= new int[val.length+1][capacity+1]; 
        for(int i=0;i<=val.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return ZOKnapsack(capacity, val, wt, n, dp);
    }
}
