/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
	    int[] arr={100, 300, 300, 200};
	    int k=2;
		int i=0; int j=k-1;
        int currsum=0;
        for(int a=i;a<=j;a++){
            currsum+=arr[a];
        }
        int maxsum=currsum;
        while(j<arr.length-1){
            currsum=currsum-arr[i]+arr[j+1];
            i++;
            j++;
            if(currsum>maxsum){
                maxsum=currsum;
            }
        }
        System.out.print(maxsum);
	}
}

