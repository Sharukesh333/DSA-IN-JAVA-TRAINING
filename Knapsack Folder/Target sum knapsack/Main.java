// User function Template for Java

class Solution {
    static int subsetdp(int[] arr,int sum,int n){
        if(n==0){
            if(sum==0){
                return 1;
            }else{
                return 0;
            }
            
        }
        
        if(arr[n-1]<=sum){
            return subsetdp(arr,sum-arr[n-1],n-1) + subsetdp(arr,sum,n-1);
        }else{
            return subsetdp(arr,sum,n-1);
        }
        
        
    }
    static int findTargetSumWays(int N, int[] arr, int d) {
        // code here
        int sum=0;
        for(int i:arr){
            sum +=i;
        }
        if((sum+d)%2!=0){
            return 0;
        }
        
        int target=(sum+d)/2;
        return subsetdp(arr,target,arr.length);
        
        
    }
}