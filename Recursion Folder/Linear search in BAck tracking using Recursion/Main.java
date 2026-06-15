public class Main
{
    public static int  linearSearch(int[] arr,int n,int target){
        if(n<0){
            return -1;
        }
        int k=linearSearch(arr,n-1,target);
        if(arr[n]==target){
            return n;
        }
        return k;
    }
	public static void main(String[] args) {
	    int[] arr={1,4,5,6,7,0};
	    System.out.print(linearSearch(arr,arr.length-1,7));
	}
}