/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{   
	public static void main(String[] args) {
	    int[] prices={7,1,5,3,6,4};
	    int maxprofit=0;
	    int buy=prices[0];
	    for(int i=1;i<prices.length;i++){
	        if(prices[i]<buy){
	            buy=prices[i];
	        }
	        else if(prices[i]-buy>maxprofit){
	            maxprofit=prices[i]-buy;
	        }
	    }
	    System.out.print(maxprofit);
	}
}
