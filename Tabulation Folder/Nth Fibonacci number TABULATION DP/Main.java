class Solution {
    public int nthFibonacci(int n) {
        // code here
        int[] dp=new int[n+1];
        for(int i=0;i<=n;i++){
            if(i==0||i==1){
                dp[i]=i;
            }
            else{
                dp[i]=dp[i-1]+dp[i-2];
            }
        }
            return dp[n];
            
    }    
}