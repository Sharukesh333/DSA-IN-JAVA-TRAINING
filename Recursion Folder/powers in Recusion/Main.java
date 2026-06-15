/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static int apowerb(int a,int b){
	        if(b==0){
	            return 1 ;
	        }
	        return a*apowerb(a,b-1);
	    }
	    
	public static void main(String[] args) {
	    System.out.print(apowerb(2,5));
	}
}
