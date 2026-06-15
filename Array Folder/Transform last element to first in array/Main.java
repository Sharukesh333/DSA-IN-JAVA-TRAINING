/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		int[] arr={1,2,3,4,6,7};
		int l=arr.length;
		int temp=arr[l-1];
		for(int i=l-1;i>0;i--){
		    arr[i]=arr[i-1];
		}
		arr[0]=temp;
		for(int j=0;j<l;j++){
		    System.out.print(arr[j]+" ");
		}
	}
}
