// User function Template for Java

class Solution {
    int countZeroes(int[] arr) {
      int low=0;
      int high=arr.length-1;
      int x=1;
      while(low<=high){
      int mid=(low+high)/2;
      if(arr[mid]==x){
        if( mid==arr.length-1||arr[mid]!=arr[mid+1]){
            return arr.length-mid-1;
          }
        else{
              low=mid+1;
          }
        } 
        else if(arr[mid]>x){
             low=mid+1;
           
        }else if(arr[mid]<x){
            high=mid-1;
          
        }
       }
       return arr.length ;
    }
}    
