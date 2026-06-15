/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    public static int findmax(int[] arr,int max,int n){
        if(n==0){
            return  max;
        }
        if(max<arr[n-1]){
            max=arr[n-1];
        }
        return findmax(arr,max,n-1);
    }
	public static void main(String[] args) {
        int[] arr={3,2,33,45,69,0,49};
        int res=findmax(arr,Integer.MIN_VALUE,arr.length);
        System.out.print(res);
        
            
	}
}
