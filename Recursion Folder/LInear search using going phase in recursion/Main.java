/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    public static int  linearSearch(int[] arr,int n,int target){
        if(n<0){
            return -1;
        }
        if(arr[n]==target){
            return n;
        }
        return linearSearch(arr,n-1,target);
    }
	public static void main(String[] args) {
	    int[] arr={1,4,5,6,7,0};
	    System.out.print(linearSearch(arr,arr.length-1,7));
		
	}
}
