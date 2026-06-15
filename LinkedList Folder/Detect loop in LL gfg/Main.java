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
    public boolean detectLoop(Node head) {
        if(head.next== null){
            return false;
        }
        Node fast=head,slow=head;
        while(true){
            fast=fast.next.next;
            slow=slow.next;
            if(fast==slow){
                return true;
            }
            if(fast==null || fast.next==null){
                return false;
            }
        }
    }
}
        // // code here
        // HashSet<Node> hs=new HashSet<>();
        // Node temp=head;
        // while(temp.next!=null){
        //     if(hs.contains(temp)){
        //         return true;
        //     }
        //     else{
        //         hs.add(temp);
        //         temp=temp.next;
        //     }
        // }
        // return false;
        
        