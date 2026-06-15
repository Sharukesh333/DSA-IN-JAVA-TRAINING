/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    public static boolean palindrome(int[] arr,int i,int j){
        if(i>j){
            return true;
        }
        if(arr[i]!=arr[j]){
            return false;
        }
        return palindrome(arr,i+1,j-1);
        
    }
	public static void main(String[] args) {
		int[] arr={1,2,3,2,1};
		System.out.print(palindrome(arr,0,arr.length-1));
		
	}
}
