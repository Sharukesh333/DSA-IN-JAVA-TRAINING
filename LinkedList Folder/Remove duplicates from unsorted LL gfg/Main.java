class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}


class Solution {
    // Function to remove duplicates from unsorted linked list.
    public Node removeDuplicates(Node head) {
        // Your code here
        HashSet <Integer> hs=new HashSet<>();
        hs.add(head.data);
        Node temp=head;
        while(temp.next!=null){
            if(hs.contains(temp.next.data)){
                temp.next=temp.next.next;
            }
            else{
                hs.add(temp.next.data);
                temp=temp.next;
            }
        }
        return head;
    }
}