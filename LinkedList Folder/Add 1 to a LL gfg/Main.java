/*
class Node{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/

class Solution {
    
    public Node revLL(Node head){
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
    
    public Node addOne(Node head) {
        Node revhead=revLL(head);
        Node temp=revhead;
        while(temp!=null){
            if(temp.data<9){
                temp.data+=1;
                break;
            }
            else if(temp.next==null){
                temp.data=0;
                temp.next=new Node(1);
                break;
            }else{
                temp.data=0;
                temp=temp.next;
            }
        }
        
        return revLL(revhead);
        
    }
}