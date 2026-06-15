/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    public static int binarySearch(int[] arr,int i,int j,int target){
        if(i>j){
            return -1;
        }
        int mid=(i+j)/2;
        if(arr[mid]==target){
            return mid;
        }
        if(arr[mid]<target){
            return binarySearch(arr,mid+1,j,target);
        }else{
        return binarySearch(arr,i,mid-1,target);
        }
    }
	public static void main(String[] args) {
	    int[] arr={1,2,3,4,5,6,7};
	    int res=binarySearch(arr,0,arr.length-1,3);
		System.out.println(res);
	}
}
