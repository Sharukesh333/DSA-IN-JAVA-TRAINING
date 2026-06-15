class Solution {
    Node reverseList(Node head) {
            if(head==null || head.next==null){
            return head;
        }
        Node temp=reverseList(head.next);
        head.next.next=head;
        head.next=null;
        return temp;
    
    }
}
