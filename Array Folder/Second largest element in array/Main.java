/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		int[] arr={2,20,5,6,20,7,8,19};
		int f_max=arr[0];
		int s_max=-1;
		for(int i=1;i<arr.length;i++){
		    if(f_max<arr[i]){
		        s_max=f_max;
		        f_max=arr[i];
		    }else if(s_max<arr[i] && arr[i]!=f_max){
		        s_max=arr[i];
		       
		    }
		}
		System.out.print(s_max); 
		
	}
}
