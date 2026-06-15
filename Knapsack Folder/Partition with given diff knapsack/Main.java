class Solution {
    static int check(int[] arr,int sum,int n,int dp[][]){
        if(n==0){
        if(sum==0){
            return 1;
        }
        else{
            return 0;
        }
        }
        if(dp[n][sum]==-1)
        {
        if(arr[n-1]<=sum){
            dp[n][sum]= check(arr,sum-arr[n-1],n-1,dp) +check(arr,sum,n-1,dp);
        }
        else{
            dp[n][sum]= check(arr,sum,n-1,dp);
        }
        }
        else{
            return dp[n][sum];
        }
        return dp[n][sum];
    }
    public int countPartitions(int[] arr, int d) {
        int sum=0;
        for(int i: arr){
            sum+=i;
        }
        if((sum+d)%2==1){
            return 0;
        }
        else{
             int target=(sum+d)/2;
             int dp[][] = new int[arr.length+1][target+1];
             for(int i=0;i<=arr.length;i++){
                 Arrays.fill(dp[i],-1);
             }
             return check(arr,target,arr.length,dp);
        }
        
        
    }
}