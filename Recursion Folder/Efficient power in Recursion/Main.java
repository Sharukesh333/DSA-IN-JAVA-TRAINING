/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    public static int power(int a,int b){
        if(b==0){
            return 1;
        }
        int k=power(a,b/2);
        if(b%2==0){
            return k*k;
        }else{
            return a*k*k;
        }
    }
	public static void main(String[] args) {
	        System.out.print(power(2,5));	
	}
}




