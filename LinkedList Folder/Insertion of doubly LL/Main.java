/*
class Node
{
    int data;
    Node next;
    Node prev;
    Node(int data)
    {
        this.data = data;
        next = prev = null;
    }
}
*/


class Solution {
    Node insertAtPos(Node head, int p, int x) {
        // code here
        Node newNode =new Node(x);
        Node temp=head;
        while(p!=0){
            temp=temp.next;
            p--;
        }
        if(temp.next==null){
            temp.next=newNode;
            newNode.prev=temp;
        }
        else{
            newNode.next=temp.next;
            temp.next=newNode;
            newNode.prev=temp;
            newNode.next.prev=newNode;
        }
        return head;
    }
}