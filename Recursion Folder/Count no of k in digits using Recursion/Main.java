/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    public static int countnoofdigits(int n){
        if(n==0){
            return 0;
        }
        if(n%10 == 4){
            return 1+countnoofdigits(n/10);
        }
        return countnoofdigits(n/10);
    }
	public static void main(String[] args) {
		System.out.println(countnoofdigits(4343438));
	}
}
