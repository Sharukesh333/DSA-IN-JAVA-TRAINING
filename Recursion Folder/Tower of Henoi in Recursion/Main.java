/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
    public static void towerofHenoi(int n,String s,String d,String h){
        if(n==0){
            return;
        }
        towerofHenoi(n-1,s,h,d);
        System.out.println("Move a disc from " + s + " to "+ d);
        towerofHenoi(n-1,h,d,s);
    }
	public static void main(String[] args) {
		towerofHenoi(3,"Source","destination","helper");
	}
}
