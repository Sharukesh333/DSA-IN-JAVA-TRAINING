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
		Stack <Integer> st=new Stack<>();
		st.push(5);
		st.push(10);
		st.push(1);
		st.push(15);
		st.push(3);
		
		System.out.println(st.peek());
		st.pop();
		System.out.println(st.peek());
		System.out.println(st.size());
		System.out.println(st.isEmpty());
		
	}
}
