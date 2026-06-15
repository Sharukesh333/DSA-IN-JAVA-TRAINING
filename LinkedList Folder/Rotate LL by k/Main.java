/*
class Node {
    int data;
    Node next;

    Node(int d){
        data=d;
        next=null;
   }
}
*/

class Solution {
    public Node rotate(Node head, int p) {
        // code here
        Node temp=head;
        if(head.next==null){
            return head;
        }
        int n=0;
        Node curr=head;
        while(curr!=null){
            n++;
            curr=curr.next;
        }
        p=p%n;
        if(p==0){
            return head;
        }
       
        while(p!=1){
            temp=temp.next;
            if(temp.next==null){
                return head;
            }
            p--;
        }
        Node newHead=temp.next;
        temp.next=null;
       
        Node temp2=newHead;
        while(temp2.next!=null){
            temp2=temp2.next;
        }
        temp2.next=head;
        return newHead;
    }
}