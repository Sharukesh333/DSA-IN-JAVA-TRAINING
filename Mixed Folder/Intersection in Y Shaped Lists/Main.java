/*
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}
*/
class Solution {
    public Node intersectPoint(Node head1, Node head2) {
        // HashSet<Node> a1 = new HashSet<>();
        // Node temp1 = head1;
        // Node temp2 = head2;
        // while(temp1!= null){
        //     a1.add(temp1);
        //     temp1 = temp1.next;
        // }
        // while(temp2!= null){
        //     if(a1.contains(temp2)){
        //         return temp2;
        //     }else{
        //         temp2 = temp2.next;
        //     }
        // }
        // return temp2;
        
        Node fast=head1,slow=head1;
        while(true){
            if(fast.next == null){
                fast=head2.next;
            }
            else if(fast.next.next == null){
                fast=head2;
            }
            else{
                fast=fast.next.next;
            }
            if(slow.next==null){
                slow=head2;
            }
            else{
                slow=slow.next;
            }
            if(fast==slow){
                break;
            }
        }
        fast=head1;
        while(fast!=slow){
            fast=fast.next;
            if(fast==slow){
                break;
            }
            slow=slow.next;
        }
        return fast;
    }
}