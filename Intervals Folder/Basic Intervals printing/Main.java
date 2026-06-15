/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	public static void main(String[] args) {
        int[][] Intervals=new int [5][2];
        Intervals[0][0]=1;
        Intervals[0][1]=3;
        
        Intervals[1][0]=4;
        Intervals[1][1]=6;
        
        Intervals[2][0]=7;
        Intervals[2][1]=9;
        
        Intervals[3][0]=10;
        Intervals[3][1]=13;
        
        Intervals[4][0]=14;
        Intervals[4][1]=16;
        
        int l=Intervals.length;
        for(int i=0;i<l;i++){
            System.out.println(Intervals[i][0]+" " + Intervals[i][1]);
        }
        
	}
}
