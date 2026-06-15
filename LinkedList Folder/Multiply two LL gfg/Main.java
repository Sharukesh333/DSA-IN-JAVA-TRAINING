/*Node is defined as
class Node
{
    int data;
    Node next;
    Node(int data) {
        this.data=data;
        this.next = null;
    }
}*/

class Solution {
    public long nodetonum(Node head){
        Node temp=head;
        long num=0;
        while(temp!=null){
            num=num*10+temp.data;
            temp=temp.next;
        }
        return num;
    }
    public long multiplyTwoLists(Node first, Node second) {
        
        long f=nodetonum(first);
        long s=nodetonum(second);
        
        return (f*s)%1000000007;
        
    }
}