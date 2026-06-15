
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}


class Solution {
    Node reverseList(Node head) {
        // code here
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
}

// Method 2
class Solution {
    Node reverseList(Node head) {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node next = curr.next;  // store next
            curr.next = prev;       // reverse pointer
            prev = curr;            // move prev
            curr = next;            // move curr
        }

        return prev;
    }
}

// method 3
class Solution {
     Node cur = head , prev = null , after;
        while(cur!= null){
            after=cur.next;
            cur.next = prev ;
            prev = cur ;
            cur = after ;
            //after = after.next;
        }
        return prev;
}    