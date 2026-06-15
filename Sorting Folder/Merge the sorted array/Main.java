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
		int[] a={1,1,1,4,5,6,8,8,8};
		int[] b={2,3,5,7,9,10};
		ArrayList <Integer> res=new ArrayList<>();
		int i=0,j=0;
		int len =a.length;
		int  len2 =b.length;
		while(i< len  && j< len2 ){
		    if(a[i]<=b[j]){
		        res.add(a[i]);
		        i++;
		    }else if( a[i]>b[j]){
		        res.add(b[j]);
		        j++;
		    }
		  
		}
		while(i<len){
		    res.add(a[i]);
		    i++;
		}
		while(j<len2){
		    res.add(b[j]);
		    j++;
		}
		System.out.print(res);
	}
}
