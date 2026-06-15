/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		int[] arr={1,2,0,2,0,1,0,2,0};
		int n=arr.length;
		int i=0,k=0,j=n-1;
		while(k<=j){
		    if(arr[k]==0){
		        int temp=arr[i];
		        arr[i]=arr[k];
		        arr[k]=temp;
		        k++;
		        i++;
		    }else if(arr[k]==2){
		        int temp=arr[j];
		        arr[j]=arr[k];
		        arr[k]=temp;
		        j--;
		    }else{
		        k++;
		    }
		}
		
		for(int a=0;a<n;a++)
		System.out.print(arr[a] +" ");
	}
}
