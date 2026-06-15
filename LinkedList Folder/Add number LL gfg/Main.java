/*
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}
*/

class Solution {
    public static Node reverseList(Node head) {
        // code here
        Node cur = head , prev = null , after;
        while(cur!= null){
            after=cur.next;
            cur.next = prev ;
            prev = cur ;
            cur = after ;
            //after = after.next;
        }
        return prev;
    }  
    public Node addTwoLists(Node head1, Node head2) {
        // code here
        Node result=null;
        while(head1 != null && head1.data == 0){
            head1 = head1.next;
        }
        while(head2 != null && head2.data == 0){
            head2 = head2.next;
        }
        head1=reverseList(head1);
        head2=reverseList(head2);
        int carry=0;
        Node temp1=head1,temp2=head2;
        while(temp1!=null && temp2!=null){
            int sum=temp1.data+temp2.data+carry;
            Node newnode= new Node(sum%10);
            newnode.next=result;
            result=newnode;
            carry=sum/10;
            temp1=temp1.next;
            temp2=temp2.next;
            
        }
        while(temp1!=null){
            int sum=temp1.data+carry;
            Node newnode= new Node(sum%10);
            newnode.next=result;
            result=newnode;
            carry=sum/10;
            temp1=temp1.next;
        }
        while(temp2!=null){
            int sum=temp2.data+carry;
            Node newnode= new Node(sum%10);
            newnode.next=result;
            result=newnode;
            carry=sum/10;
            temp2=temp2.next;
        }
    
       if(carry !=0){
           Node newnode =new Node(1);
           newnode.next=result;
           result=newnode;
       } 
       return result;
    }
    
}