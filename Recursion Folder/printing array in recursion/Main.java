/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    public static void printArray(int[] arr,int n){
        if(n==0){
            return;
        }
        printArray(arr,n-1);
        System.out.print(arr[n-1]+" ");
        
        
        
    }
	public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9,0};
        printArray(arr,arr.length);
        
	}
}
