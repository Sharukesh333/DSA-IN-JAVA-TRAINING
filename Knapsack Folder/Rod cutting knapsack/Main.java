class Solution {
    public int rodcutting(int[] price,int rodlength,int n,int[][] dp){
        if(rodlength==0 || n==0){
            return 0;
        }
        int cut=0, notcut=0;
        if(dp[n][rodlength]==-1){
        if(n<=rodlength){
            cut=price[n-1]+rodcutting(price,rodlength-n,n,dp);
        }
        notcut=rodcutting(price,rodlength,n-1,dp);
        return dp[n][rodlength]= Math.max(cut,notcut);
        
        }
        return dp[n][rodlength];
    }
    public int cutRod(int[] price) {
        // code here
        int rodlength=price.length;
        int n=price.length;
        int[][] dp=new int[n+1][n+1];
        for(int i=0;i<=n;i++){
            Arrays.fill(dp[i],-1);
        }
        return rodcutting(price,rodlength,n,dp);
    }
}