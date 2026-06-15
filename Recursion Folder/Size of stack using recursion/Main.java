/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;
public class Main
{
    
    //Method 1
    public static int stackSize(Stack<Integer> st,int size){
        if(st.isEmpty()){
            return size;
        }
        int k=st.pop();
        int p=stackSize(st,size+1);
        st.push(k);
        return p;
    }
    
    
    //Method 2
    public static int stackSize2(Stack<Integer> st){
        if(st.isEmpty()){
            return 0;
        }
        int k=st.pop();
        int p=1+stackSize2(st);
        st.push(k);
        return p;
    }
	public static void main(String[] args) {
		Stack <Integer> st=new Stack <>();
		st.push(10);
		st.push(20);
		st.push(30);
		st.push(40);
		st.push(50);
		int res1= stackSize2(st);
		int res= stackSize(st,0);
		System.out.println(res1);
		System.out.print(res);
	}
}
