/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		int[] arr={1,2,3,4,5,7,8,9,10,11,6,14,12};
		int n=arr.length +1;
		long sum=(long)n*(n+1)/2;
		long arrsum=0;
		for(int i=0;i<n-1;i++){
		    arrsum+=arr[i];
		}
		System.out.print((int)sum-arrsum);
	}
}
