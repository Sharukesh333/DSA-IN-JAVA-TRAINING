class GFG {
    ArrayList<Integer> find(int arr[], int x) {
        
      ArrayList<Integer> ar=new  ArrayList<>();
      int low=0,high=arr.length-1;
      while(low<=high){
      int mid=(low+high)/2;
      if(arr[mid]==x){
           if( mid==0||arr[mid]!=arr[mid-1]){
             ar.add(mid);
             break;
          }else{
              high=mid-1;
           }
        } 
            else if(arr[mid]<x){
             low=mid+1;
          }
            else if(arr[mid]>x){
            high=mid-1;
          
               }
       }
       
      low=0;
      high=arr.length-1;
      while(low<=high){
      int mid=(low+high)/2;
      if(arr[mid]==x){
        if( mid==arr.length-1||arr[mid]!=arr[mid+1]){
             ar.add(mid);
             break;
          }
        else{
              low=mid+1;
          }
        } 
        else if(arr[mid]<x){
             low=mid+1;
           
        }else if(arr[mid]>x){
            high=mid-1;
          
               }
       }
       
    if(ar.size()!=2){
        ar.add(-1);
        ar.add(-1);
    }
        
        return ar;
   
    }
}