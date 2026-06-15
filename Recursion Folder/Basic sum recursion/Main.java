/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    public static int sum(int n){
        if(n==0){
            return 0;
        }
        // if(n%2==0){
        //     return n+sum(n-2);
        // }else{
        //     return sum(n-1); 
        // }
        int k=0;
        if(n%2==0){
            k=n;
        }
        return k+sum(n-1);
        
    }
	public static void main(String[] args) {
	    System.out.print(sum(10));
	}
}
