/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		int[] arr={7,6,4,1,2,3};
		int n=arr.length + 1;
		for(int i=1;i<=n;i++){
		    boolean flag=false;
		    for(int j=0;j<n-1;j++){
		        if(arr[j]==i){
		            flag=true;
		            break;
		        }
		    }
		    if(flag==false){
		            System.out.print(i +" ");
		            
		    }
		}
	} 
}
