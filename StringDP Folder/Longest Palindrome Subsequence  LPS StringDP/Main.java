// class Solution {
//     static int subsequence(String s1, String s2,int n,int m,int[][] dp){
//         if(n==0 || m==s2.length()){
//             return 0;
//         }
//         if(dp[n][m]==-1){
//             if(s1.charAt(n-1)==s2.charAt(m)){
//                 return dp[n][m]=1+subsequence(s1,s2,n-1,m+1,dp);
//             }
//             else{
//                 dp[n][m]=Math.max(subsequence(s1,s2,n-1,m,dp),subsequence(s1,s2,n,m+1,dp));
//             }
//         }
//         return dp[n][m];
//     }
    
//     public int longestPalinSubseq(String s1) {
//         // code here
//         int n=s1.length();
       
//         int[][]dp=new int[n+1][n+1];
//         for(int i=0;i<=n;i++){
//             Arrays.fill(dp[i],-1);
//         }
//         return subsequence(s1,s1,n,0,dp);
        
//     }
// }




class Solution {
    static int subsequence(String s1, String s2,int n,int m,int[][] dp){
        if(n==0 || m==0){
            return 0;
        }
        if(dp[n][m]==-1){
            if(s1.charAt(n-1)==s2.charAt(m-1)){
                return dp[n][m]=1+subsequence(s1,s2,n-1,m-1,dp);
            }
            else{
                dp[n][m]=Math.max(subsequence(s1,s2,n-1,m,dp),subsequence(s1,s2,n,m-1,dp));
            }
        }
        return dp[n][m];
    }
    static int longestPalinSubseq(String s1) {
        // code here
        String s2="";
        for(int i=s1.length()-1;i>=0;i--){
            s2+=s1.charAt(i);
        }
        int n=s1.length();
        int m=s2.length();
        int[][]dp=new int[n+1][m+1];
        for(int i=0;i<=n;i++){
            Arrays.fill(dp[i],-1);
        }
        return subsequence(s1,s2,n,m,dp);
    }
}