/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		int[] arr={2,3,8,5,6,7,8,9,0,1};
		for(int i=0;i<arr.length;i++){
		    for(int j=i;j<arr.length;j++){
		        for(int k=i;k<=j;k++){
		            System.out.print(arr[k] +"   ");
		        }
		        System.out.println(" ");
		    }
		    System.out.println(" ");
		}
	}
}
