/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
		int[] arr={1,0,2,0,2,1,0,2};
		int zeros=0;
		int ones=0;
		int twos=0;
		for(int i=0;i<arr.length;i++){
		    if(arr[i]==0){
		        zeros++;
		    }
		    if(arr[i]==1){
		        ones++;
		    }
		    if(arr[i]==2){
		        twos++;
		    }
		}
		int i=0;
		while(zeros!=0){
		    arr[i++]=0;
		    zeros--;
		}
		while(ones!=0){
		    arr[i++]=1;
		    ones--;
		}
		while(twos!=0){
		    arr[i++]=2;
		    twos--;
		}
		for(int j=0;j<arr.length;j++){
		    System.out.print(arr[j] + " ");
		}
		
	}
}
