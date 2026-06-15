/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
class Node{
    int data;
    Node next;
    Node(int x){
       data=x;
       next=null;
    }
}
public class Main
{
    public static void insertAtEnd(Node head, int x){
		Node newnode = new Node(x);
		Node temp=head;
		while(temp.next!=null){
		    temp=temp.next;
		}
		temp.next=newnode;
    }
    public static void insertAfterNode(Node head,int x, int d){
        Node newnode=new Node(x);
        Node temp=head;
        while(temp.data!=d){
            temp=temp.next;
        }
        newnode.next=temp.next;
        temp.next=newnode;
    } 
    public static void deleteNode(Node head,int x){
        Node temp=head;
        while(temp.next.data!=x){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        
    }
    public static Node deleteFirstNode(Node head){
        return head.next;
    }
    public static Node insertAtBeginning(Node head,int x){
        Node newnode=new Node(x);
        newnode.next=head;
        head=newnode;
        return head;
    }
    
    public static void printlist(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
        System.out.println(temp);
    }    
    
	public static void main(String[] args) {
	    Node n=new Node(5);
	    insertAtEnd(n,1);
	    insertAtEnd(n,2);
	    insertAtEnd(n,6);
	    insertAtEnd(n,7);
	    insertAfterNode(n,100,2);
	    deleteNode(n,2);
	    n=deleteFirstNode(n);
	    n=insertAtBeginning(n,200);
	    printlist(n);
	}
}
