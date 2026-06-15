/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;
class stack{
	    int top;
	    int[] arr;
	    public stack(int n){
	        arr=new int[n];
	        top=-1;
	    }
	    public void push(int a){
	        if(top!=arr.length-1){
	        top++;
	        arr[top]=a;
	        }else{
	            System.out.print("Stack size is full");
	        }
	    }
	    public int peek(){
	        if(top!= arr.length)
	            return arr[top];
	        else{
	            return -1;	        } 
	    }
	    public boolean isEmpty(){
	        return (top==-1); 
	    }
	    public void pop(){
	        if(top==-1){
	            System.out.println("Cannot delete from empty Stack");
	        }else{
	            top--;
	        }
	    }

 
	public static void main(String[] args) {
	    stack st=new stack(6);
	    st.push(0);
	    st.push(7);
	    st.push(2);
	    System.out.print( st.peek());
	}
}

