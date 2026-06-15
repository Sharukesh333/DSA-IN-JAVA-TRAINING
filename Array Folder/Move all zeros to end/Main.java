/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		int[] arr={4,2,0,5,0,0,1};
		int i=0;
		while(i< arr.length && arr[i]!=0){
		    i++;
		}
		int j=i+1;
		for(;j<arr.length;j++){
		if(arr[j]!=0){
		    int temp=arr[i];
		    arr[i]=arr[j];
		    arr[j]=temp;
		    i++;
		    
	    	}
	    }
	    for(int k=0;k<arr.length;k++){
	        System.out.print(arr[k]+" ");
	    }
	}
}
