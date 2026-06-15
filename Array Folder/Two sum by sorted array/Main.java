/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		int[] arr={1,2,3,4,5};
		int n=arr.length;
		int target =7;
		ArrayList<Integer> res=new ArrayList<>();
		int i=0,j=n-1;
		while(i<j){
		int sum=arr[i]+arr[j];
		    if(sum==target){
		        res.add(i+1);
		        res.add(j+1);
		        break;
		    }
		    else if(sum<target){
		        i++;
		       
		    }
		    else if(sum>target){
		         j--;
		    }
		}
		if(i==j){
		res.add(-1);
		res.add(-1);
		}
		System.out.print(res);
	}
}
