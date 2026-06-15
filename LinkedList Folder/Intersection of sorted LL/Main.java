 class Node {
   int data;
    Node next;
    Node(int d)  { data = d;  next = null; }
}


class Solution {
    public static Node findIntersection(Node head1, Node head2) {
        Node dummyNode=new Node(0);
        Node temp=dummyNode;
        Node t1=head1 ,t2=head2 ;
        while(t1!=null && t2!=null){
            if(t1.data == t2.data){
                Node newnode = new Node(t1.data);
                temp.next=newnode;
                temp=temp.next;
                t1=t1.next;
                t2=t2.next;
            }
            else if(t1.data>t2.data){
                t2=t2.next;
            }
            else if(t1.data<t2.data)
                t1=t1.next;
        }
        return dummyNode.next;
        
    }
}