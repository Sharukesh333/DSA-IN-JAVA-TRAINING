// User function Template for Java

class Solution {
    public int findMaximum(int[] arr) {
        // code here
        int i=0;
        int j=arr.length-1;
        while(i<=j){
            int mid=(i+j)/2;
            if(arr[mid]>arr[mid+1] && arr[mid]>arr[mid-1] ){
                return arr[mid];
                
            }
            else if( arr[mid]<arr[mid+1]){
                i=mid+1;
            }
            else{
                j=mid-1;
            }
        }
        return -1;
        
    }
}