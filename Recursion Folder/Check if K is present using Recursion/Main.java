/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    public static boolean check(int n,int k){
        if(n==0){
            return false;
        }
        if(n%10==k){
            return true;
        }
        return check(n/10,k);
        
    }
	public static void main(String[] args) {
		System.out.println(check(2930,0));
	}
}
