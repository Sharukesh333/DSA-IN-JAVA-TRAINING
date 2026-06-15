class Solution {
    public int mySqrt(int x) {
        long i=1;
        long j=x;
        while(i<=j){
            long mid=(i+j)/2;
            long sq=mid*mid;
            if(sq==x){
                return (int)mid;   
            }
            else if(sq<x){
                i=mid+1;
            }
            else{
                j=mid-1;
            }
            
        }
       return (int)i-1; 
    }
}