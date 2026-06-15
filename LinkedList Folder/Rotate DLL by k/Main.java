class Solution {
    public Node rotateDLL(Node head, int p) {
        // code here..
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
        newHead.prev=null;
       
        temp=newHead;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=head;
        head.prev=temp;
        return newHead;
    }
}