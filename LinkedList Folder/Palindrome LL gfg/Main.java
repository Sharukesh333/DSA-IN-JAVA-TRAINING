/*
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}*/

class Solution {
    
    public Node revlist(Node head){
        Node prev=null;
        Node curr=head;
        Node aft=curr.next;
        while(curr!=null){
            curr.next=prev;
            prev=curr;
            curr=aft;
            if(aft!=null){
            aft=aft.next;
                
            }
        }
        return prev;
    }
    
    public boolean isPalindrome(Node head) {
        Node fast=head,slow=head;
        while(fast!=null &&  fast .next!= null){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node rev=revlist(slow);
        Node temp=rev;
        Node temp1=head;
        while(temp!=null){
            if(temp.data==temp1.data){
                temp=temp.next;
                temp1=temp1.next;
            }
            else{
                return false;
            }
        }
        return true;
    }
}