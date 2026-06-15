/*Complete the function below*/
class Solution {
    public int findExtra(int a[], int b[]) {
        int i=0;
        int j=a.length-1;
        while(i<j){
            int mid=(i+j)/2;
            if(a[mid]==b[mid]){
                i=mid+1;
            }
            else{
                j=mid;
            }
        }
        return i;
    }
}
