/*
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    Node deleteNode(Node head, int key) {
        // code here
        Node temp=head;
        if(head.data==key){
            while(temp.next!=head){
                temp=temp.next;;
            }
            temp.next=temp.next.next;
            return temp.next;
        }
        while(true){
            if(temp.next.data==key){
                temp.next=temp.next.next;
                break;
            }
            temp=temp.next;
            if(temp==head){
                break;
            }
        }
        return head;
    }
}