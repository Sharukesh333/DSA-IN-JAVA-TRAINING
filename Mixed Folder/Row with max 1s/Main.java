// User function Template for Java

class Solution {
    public int rowWithMax1s(int arr[][]) {
        // code here
        int n=arr.length-1;
        int m=arr[0].length-1;
        int i=0;
        int j=m;
        int maxrow=-1;
        while(j>=0 && i<=n){
            if(arr[i][j]==1){
                maxrow=i;
                j--;
            }else{
                i++;
            }
            
        }
        return maxrow;
    }
}