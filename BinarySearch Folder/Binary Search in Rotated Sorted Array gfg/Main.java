class Solution {
    int search(int[] arr, int key) {
        // code here
        int i=0,j=arr.length-1;
        while(i<=j){
            int mid=(i+j)/2;
            if(arr[mid]==key){
                return mid;
            }
            else if(arr[mid]<=arr[j]){
                if(key>arr[mid] && key<=arr[j]){
                    i=mid+1;
                }
                else{
                    j=mid-1;
                }
            }
            else if(arr[mid]>=arr[i]){
                if(key>=arr[i] && key<arr[mid]){
                    j=mid-1;   
                }else{
                    i=mid+1;
                }
            }
            
            
        }
        return -1;
        
    }
}