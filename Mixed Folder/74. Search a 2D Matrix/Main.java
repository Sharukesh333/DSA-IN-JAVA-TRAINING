class Solution {
    public static boolean matSearch(int mat[][], int x) {
        int n=mat.length-1;
        int m=mat[0].length-1;
        int i=0;
        int j=m;
        while(i<=n && j>=0){
            if(mat[i][j]==x){
                return true;
            }else if(mat[i][j]<x){
                i++;
            }
            else{
                j--;
            }
        }
        return false;
    }
}

class Solution {
    public boolean searchMatrix(int[][] arr, int x) {
         int n=arr.length;
        int m=arr[0].length;
        int i=0;
        int j=(m*n)-1;
        while(i<=j){
            int mid=(i+j)/2;
            int val=arr[mid/m][mid%m];
            if(val==x){
                return true;
            }else if(val<x){
                i=mid+1;
            }else{
                j=mid-1;
            }
        }
        return false;
    }
}