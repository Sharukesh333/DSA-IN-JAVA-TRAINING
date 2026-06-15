/*
class Node {
    int data;
    Node next;

    Node(int x)
    {
        data = x;
        next = null;
    }
};
*/

class Solution {
    public int cycleStart(Node head) {
        // code here
        Node fast=head,slow=head;
        while(true){
            fast=fast.next.next;
            slow=slow.next;
            if(fast==slow){
                break;
            }
            if(fast==null || fast.next==null){
                return -1;
            }
        }
            slow=head;
            while(slow!=fast){
                slow=slow.next;
                fast=fast.next;
            }
        return slow.data;
    }
}