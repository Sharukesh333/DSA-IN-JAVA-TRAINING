/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    public static void revArray(int[] arr,int i,int j){
        if(i>j){
            return;
        }
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        revArray(arr,i+1,j-1);
        
    }
	public static void main(String[] args) {
        int[] arr={1,2,3,4,45,5 };
        revArray(arr,0,arr.length-1);
        for(int a:arr){
            System.out.print(a+" ");
        }
	}
}
