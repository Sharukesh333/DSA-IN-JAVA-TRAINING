/*
class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}
*/

class Solution {
    Node sortedMerge(Node head1, Node head2) {
        // code here
        Node temp1=head1;
        Node temp2=head2;
        Node dummy=new Node(0);
        Node res =dummy;
        
        while(temp1!=null && temp2!=null){
            if(temp1.data<=temp2.data){
                res.next=temp1;
                temp1=temp1.next;
            }
            else if(temp2.data<temp1.data){
                res.next=temp2;
                temp2=temp2.next;
            }
            res=res.next;
        }
        if(temp1!=null){
            res.next=temp1;
        }
        if(temp2!=null){
            res.next=temp2;

        }
        return dummy.next;
    }
}