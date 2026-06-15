
class Solution {
    public void mergeArrays(int a[], int b[]) {
        // code here
        int i=0,j=a.length-1;
        while(i<b.length && j>=0){
            if(a[j]>b[i]){
                int temp=a[j];
                a[j]=b[i];
                b[i]=temp;
            }
            j--;
            i++;
        }
        Arrays.sort(a);
        Arrays.sort(b);
        
		
    }
}
